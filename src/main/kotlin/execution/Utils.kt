package dev.apollointhehouse.execution

import dev.apollointhehouse.asm.Address
import dev.apollointhehouse.asm.Instruction
import dev.apollointhehouse.toBinString

object Utils {
    fun execute(instructions: List<Instruction.Raw>, debug: Boolean = false) {
        val memory = Memory()

        println("Instructions:")
        println(instructions)
        println()

        val hexFormat = HexFormat {
            upperCase = true
            number {
                removeLeadingZeros = true
                minLength = 4
            }
        }

        println("Writing instructions to memory:")
        instructions.forEachIndexed { ptr, (bin) ->
            println("${":%04d".format(ptr)} : ${bin.toBinString(1)} | ${bin.toHexString(hexFormat)}")
            memory.store(Address.Raw(ptr.toUByte()), bin)
        }
        println()

        println("Starting Execution:")
        val controlUnit = ControlUnit(
            memory = memory,
            debug = debug
        )
        try {
            while (true) {
                controlUnit.clock()
            }
        } catch (_: HaltException) {}

        println()
        println("Execution Completed!")

        println()
        println("Memory:")
        print(memory.toString())
    }
}