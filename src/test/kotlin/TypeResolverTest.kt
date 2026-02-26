import org.example.DocTag
import org.example.TypeResolver
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TypeResolverTest {
    @Test
    fun `Standard Type`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(DocTagImpl("User"))
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$user")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(PhpTypeImpl("User"), inferredType)
    }

    @Test
    fun `Union Type`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(DocTagImpl("string|int"))
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$id")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(
            UnionTypeImpl(listOf(PhpTypeImpl("string"), PhpTypeImpl("int"))),
            inferredType
        )
    }

    @Test
    fun `Named Tag`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(DocTagImpl("Logger \$log"))
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$log")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(
            PhpTypeImpl("Logger"),
            inferredType
        )
    }

    @Test
    fun `Named Mismatch`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(DocTagImpl("Admin \$adm"))
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$guest")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(
            PhpTypeImpl("mixed"),
            inferredType
        )
    }

    @Test
    fun `Multiple Tags`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(
            DocTagImpl("int \$id"),
            DocTagImpl("string \$name ")
        )
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$name")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(
            PhpTypeImpl("string"),
            inferredType
        )
    }
    @Test
    fun `Fallback`() {
        val tagsByName: MutableMap<String, List<DocTag>> = HashMap()
        tagsByName["var"] = listOf(
            DocTagImpl("int \$id"),
            DocTagImpl("string \$name ")
        )
        val docBlock = PhpDocBlockImpl(tagsByName)
        val phpVar = PhpVariableImpl(docBlock, "\$guest")

        val inferredType = TypeResolver.inferTypeFromDoc(phpVar, TypeFactoryImpl())
        assertEquals(
            PhpTypeImpl("mixed"),
            inferredType
        )
    }

}