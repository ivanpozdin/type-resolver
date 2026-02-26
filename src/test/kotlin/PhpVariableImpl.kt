import org.example.PhpDocBlock
import org.example.PhpVariable

class PhpVariableImpl(val varDocBlock: PhpDocBlock?, val varName: String): PhpVariable {
    override fun getDocBlock(): PhpDocBlock? {
        return varDocBlock
    }

    override fun getName(): String {
        return varName
    }
}