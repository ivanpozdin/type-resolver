package org.example

import org.example.TypeResolver.MIXED


/**
 * Determines the type of PHP variable based on its documentation block.
 *
 * This object resolves PHP variable types by parsing PHPDoc tags (specifically @var tags)
 * from the variable's documentation block. It supports both standard type declarations
 * and type declarations with variable names, as well as union types separated by pipes.
 *
 */
object TypeResolver {
    const val VAR = "var"
    const val MIXED = "mixed"

    /**
     * Infers the type of PHP variable from its PHPDoc block.
     *
     * This method parses @var tags in the variable's documentation block and returns
     * the inferred type. It handles the following patterns:
     *
     * 1. Standard type declaration: `@var <type>`
     *    - Returns the parsed type
     *
     * 2. Type with variable name: `@var <type> <$varName>`
     *    - Matches the variable name and returns the type if it matches
     *
     * 3. Union types: `@var <type1>|<type2>|...`
     *    - Parses pipe-separated types and returns a union type
     *
     * If multiple standard type declarations exist without a variable name, the first
     * one is used. If a specific type with the variable's name is found, it takes
     * precedence over standard declarations.
     *
     * @param variable The PHP variable to infer the type for
     * @param typeFactory The factory used to create [PhpType] instances
     * @return The inferred [PhpType] from the documentation block, or [MIXED] type
     *         if no valid type information is found in the documentation
     *
     * @see PhpVariable
     * @see PhpType
     */
    fun inferTypeFromDoc(variable: PhpVariable, typeFactory: TypeFactory): PhpType {
        val docBlock = variable.getDocBlock()
        val mixedType = typeFactory.createType(MIXED)

        val docTags = docBlock?.getTagsByName(VAR) ?: return mixedType
        var standardType: PhpType? = null

        for (docTag in docTags) {
            // split by whitespaces
            val declaration = docTag.getValue().trim().split("\\s+".toRegex())

            // Standard Type of the form "<type>"
            if (declaration.size == 1) {
                // prevent overwriting of the standard tag
                if (standardType != null) continue
                standardType = parseType(declaration.first(), typeFactory) ?: standardType
                continue
            }

            // Skip if not of the form "<type> <name>"
            if (declaration.size != 2) continue

            val (type, varName) = declaration
            if (varName != variable.getName()) continue

            val parsedType = parseType(type, typeFactory)
            if (parsedType != null) {
                return parsedType
            }
        }

        return standardType ?: mixedType
    }


    /**
     * Parses a type string and creates the appropriate [PhpType] object.
     *
     * This function handles both single types and union types (separated by pipes).
     * For single types, it returns the parsed type directly. For union types, it
     * combines multiple types into a union type.
     *
     * @param type A type string that may contain single or pipe-separated types
     *             Examples: "string", "int|string", "array|null"
     * @param typeFactory The factory used to create [PhpType] instances
     * @return A [PhpType] object representing the parsed type, or null if no valid
     *         types were found after splitting
     */
    private fun parseType(type: String, typeFactory: TypeFactory): PhpType? {
        val types = type.split("|").map { typeFactory.createType(it) }
        if (types.size == 1) {
            return types.first()
        }
        if (types.size > 1) {
            return typeFactory.createUnionType(types)
        }
        return null
    }

}