package exercises.common.backend;

/**
 * Enumeration of supported Jasmin/JVM Opcodes.
 * <p>
 * Includes arithmetic operations, jumps, label markers, etc.
 * </p>
 */
public enum OpCode {
    ldc, imul, ineg, idiv, iadd,
    isub, istore, ior, iand, iload,
    if_icmpeq, if_icmple, if_icmplt, if_icmpne, if_icmpge,
    if_icmpgt, ifne, GOto, invokestatic, dup, pop, label
}
