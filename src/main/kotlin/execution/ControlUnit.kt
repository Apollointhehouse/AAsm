package dev.apollointhehouse.execution

import dev.apollointhehouse.asm.Address
import dev.apollointhehouse.asm.OpCode
import dev.apollointhehouse.asm.OpCode.*

private val hexFormatReg = HexFormat {
    upperCase = true
    number {
        removeLeadingZeros = true
        minLength = 1
    }
}

class ControlUnit(
    private val memory: Memory,
    private val debug: Boolean = false
) {
    private val programCounter = ProgramCounter(memory)
    private var register: UByte = 0u
    private var cRegister: Int = 0

    fun clock() {
        val data  = fetch()
        val (opCode, addr) = decode(data)

        if (debug) println("OP: $opCode, ADDR: ${addr.binary()}, REG: ${register.toHexString(hexFormatReg)}")

        execute(opCode, addr)

        programCounter.clock()
    }

    private fun fetch(): UByte {
        return programCounter.load()
    }

    private fun decode(data: UByte): Pair<OpCode, Address.Raw> {
        val opCodeValue = data and 0b00000_111.toUByte()
        val opCode = OpCode.from(opCodeValue) ?: throw IllegalStateException("Unknown OpCode: $opCodeValue")
        val addr = Address.Raw(((data.toInt() and 0b11111111) ushr 3).toUByte())

        return opCode to addr
    }

    private fun execute(opCode: OpCode, addr: Address.Raw) {
        when (opCode) {
            LOD -> {
                register = memory.load(addr)
            }
            STR -> {
                memory.store(addr, register)
            }
            ADD -> {
                register = (register + memory.load(addr)).toUByte()
            }
            SUB -> {
                register = (register - memory.load(addr)).toUByte()
            }
            CMP -> {
                val x = memory.load(addr)
                cRegister = when {
                    x >  register -> 0b00
                    x <  register -> 0b10
                    else -> 0b01
                }
            }
            JMP -> programCounter.set(addr)
            JMG -> {
                if (cRegister == 0b00) {
                    cRegister = 0b11
                    programCounter.set(addr)
                }
            }
            HLT -> throw HaltException()
        }
    }
}