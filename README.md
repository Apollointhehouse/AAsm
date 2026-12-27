# AAsm - risc 8b

## Overview
- **OpCode**: 3 bits
- **Address**: 5 bits (supporting 32 addresses)

### Registers
- **Accumulator (R)**: Primary data register.
- **Logic Register (C)**: Stores comparison results for branching.
- **Program Counter (PC)**: Points to the next instruction in memory.

## Instruction Set

| Name | OpCode | Description                                       |
|------|--------|---------------------------------------------------|
| LOD  | 0b000  | Load memory value at address into R               |
| STR  | 0b001  | Store R value into memory at address              |
| ADD  | 0b010  | R = R + value at address                          |
| SUB  | 0b011  | R = R - value at address                          |
| CMP  | 0b100  | Compare R with value at address (sets C register) |
| JMP  | 0b101  | Jump to address                                   |
| JMG  | 0b110  | Jump if value > R (from last CMP)                 |
| HLT  | 0b111  | Stop execution                                    |

## Example Program (Fibonacci)

```
FIB_START: ADD   A
           CMP   A
           JMG   END
           STR   A
           ADD   B
           CMP   B
           JMG   END
           STR   B
           JMP   FIB_START
END:       HLT

A:   .DATA 0
B:   .DATA 1
```