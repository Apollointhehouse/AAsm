package dev.apollointhehouse.execution

import dev.apollointhehouse.asm.Address
import dev.apollointhehouse.asm.Instruction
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
        val data = fetch()
        val (opCode, addr) = data.decode()

        if (debug) println("OP: $opCode, ADDR: ${addr.binary()}, REG: ${register.toHexString(hexFormatReg)}")

        execute(opCode, addr)

        programCounter.clock()
    }

    private fun fetch(): Instruction.Raw {
        return Instruction.Raw(programCounter.load())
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