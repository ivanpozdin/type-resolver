package org.example

interface PhpDocBlock {
    fun getTagsByName(tagName: String): List<DocTag>
}