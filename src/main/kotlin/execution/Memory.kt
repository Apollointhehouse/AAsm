package dev.apollointhehouse.execution

import dev.apollointhehouse.asm.Address

data class Memory(private val memory: Array<UByte> = Array(32) { 0u }) {

    fun load(address: Address.Raw): UByte = memory[address.value.toInt()]
    fun store(address: Address.Raw, value: UByte): Address.Raw {
        memory[address.value.toInt()] = value
        return address
    }

    override fun toString(): String {
        return "Memory(memory=${memory.contentToString()})"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Memory

        return memory.contentEquals(other.memory)
    }

    override fun hashCode(): Int {
        return memory.contentHashCode()
    }
}