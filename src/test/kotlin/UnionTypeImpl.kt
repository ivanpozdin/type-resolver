import org.example.PhpType
import org.example.UnionType

data class UnionTypeImpl(val types: List<PhpType>): UnionType {
}