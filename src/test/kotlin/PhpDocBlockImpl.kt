import org.example.DocTag
import org.example.PhpDocBlock

class PhpDocBlockImpl(val tagsByName: Map<String, List<DocTag>>): PhpDocBlock {
    override fun getTagsByName(tagName: String): List<DocTag> {
        return tagsByName[tagName]?: listOf()
    }
}