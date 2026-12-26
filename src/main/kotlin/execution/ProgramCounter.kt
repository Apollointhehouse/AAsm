package dev.apollointhehouse.execution

import dev.apollointhehouse.asm.Address

class ProgramCounter(val memory: Memory) {
    private var addr: UByte = 0u

    fun clock() {
        addr++
    }

    fun load(): UByte = memory.load(Address.Raw(addr))
    fun set(address: Address.Raw) {
        addr = (address.value - 1u).toUByte()
    }
}