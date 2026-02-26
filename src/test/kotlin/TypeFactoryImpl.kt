import org.example.PhpType
import org.example.TypeFactory
import org.example.UnionType

class TypeFactoryImpl: TypeFactory {
    override fun createType(typeName: String): PhpType {
        return PhpTypeImpl(typeName)
    }

    override fun createUnionType(types: List<PhpType>): UnionType {
        return UnionTypeImpl(types)
    }
}