package dev.apollointhehouse.asm

sealed interface Address {
    data class Raw(val value: UByte) : Address {
        override fun resolve(symbolTable: Map<String, Raw>): Raw =
            this

        fun binary(): String = value.toString(2).padStart(3, '0').uppercase()

        override fun toString(): String {
            return "Raw(value=${binary()})"
        }

        operator fun plus(other: UByte) = Raw((value + other).toUByte())
        operator fun plus(other: Raw) = Raw((value + other.value).toUByte())
    }
    data class Named(val name: String) : Address {
        override fun resolve(symbolTable: Map<String, Raw>): Raw =
            symbolTable.getOrElse(name) { throw IllegalArgumentException("Could not resolve name $name") }
    }

    fun resolve(symbolTable: Map<String, Raw>): Raw
}