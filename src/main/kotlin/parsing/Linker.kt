package dev.apollointhehouse.parsing

import dev.apollointhehouse.asm.ASM
import dev.apollointhehouse.asm.Address
import dev.apollointhehouse.asm.Instruction

class Linker(val parsed: List<ASM>) {
    fun link(): List<Instruction.Raw> {
        var p = 0
        val combined = mutableMapOf<String, Address.Raw>()

        for ((instructions, symbolTable) in parsed) {
            val remapped = symbolTable.mapValues { (_, address) -> Address.Raw((address.value + p.toUByte()).toUByte()) }
            combined.putAll(remapped)
            p += instructions.size
        }

        println()
        println("Combined Symbol Table:")
        println(combined)

        val instructions = parsed.flatMap { it.instructions }

        val raw = instructions.map { instr ->
            when (instr) {
                is Instruction.Raw -> instr
                is Instruction.Parsed -> {
                    Instruction.Raw(instr.opCode, instr.addr.resolve(combined))
                }
            }
        }

        println()
        println("Raw Instructions:")
        for (instr in raw) {
            println(instr)
        }

        return raw
    }

    private infix fun UByte.ushl(shift: Int) = (this.toInt() shl shift).toUByte()
}