package dev.apollointhehouse.asm

sealed interface Instruction {
    data class Parsed(val opCode: OpCode, val addr: Address) : Instruction
    data class Raw(val data: UByte) : Instruction {
        constructor(opcode: OpCode, addr: Address.Raw) : this(((opcode.code.toInt() shl 5) + addr.value.toInt()).toUByte())

        private val hexFormat = HexFormat {
            upperCase = true
            number {
                removeLeadingZeros = true
                minLength = 2
            }
        }

        fun decode(): Pair<OpCode, Address.Raw> {
            val opCodeValue = ((data.toInt() and 0b111_00000) shr 5).toUByte()
            val opCode = OpCode.from(opCodeValue) ?: throw IllegalStateException("Unknown OpCode: $opCodeValue")
            val addr = Address.Raw((data.toInt() and 0b000_11111).toUByte())

            return opCode to addr
        }

        override fun toString(): String {
            return "Instruction(data=${data.toHexString(format = hexFormat)})"
        }
    }
}