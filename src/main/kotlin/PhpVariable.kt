package org.example

interface PhpVariable {
    fun getDocBlock(): PhpDocBlock?

    fun getName(): String
}