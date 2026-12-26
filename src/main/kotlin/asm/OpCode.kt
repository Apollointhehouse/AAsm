package dev.apollointhehouse.asm

// 3 bits
enum class OpCode(val code: UByte) {
    LOD(0u),
    STR(1u),
    ADD(2u),
    SUB(3u),
    CMP(4u),
    JMP(5u),
    JMG(6u),
    HLT(7u);

    operator fun plus(addr: Int) = code or addr.toUByte()
    operator fun plus(addr: UByte) = code or addr

    companion object {
        fun from(name: String): OpCode? =
            entries.find { it.name == name }

        fun from(code: Int): OpCode? =
            entries.find { it.code == code.toUByte() }

        fun from(code: UByte): OpCode? =
            entries.find { it.code == code }
    }
}