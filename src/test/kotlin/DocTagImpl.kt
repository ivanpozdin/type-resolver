import org.example.DocTag

class DocTagImpl(val docValue: String): DocTag {
    override fun getValue(): String {
        return docValue
    }
}