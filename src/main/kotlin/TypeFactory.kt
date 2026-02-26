package org.example

interface TypeFactory {
    fun createType(typeName: String): PhpType

    fun createUnionType(types: List<PhpType>): UnionType
}