package exercises.common.backend;

import java.util.LinkedList;
import java.io.*;

/**
 * Code Generator for producing Jasmin Assembly.
 * <p>
 * Manages the list of instructions and handles file output.
 * </p>
 */
public class CodeGenerator {
    /**
     * List of instructions generated so far.
     */
    LinkedList<Instruction> instructions = new LinkedList<Instruction>();

    /**
     * Label counter.
     */
    int label = 0;

    /**
     * Generates a new unique label ID.
     * 
     * @return New label ID.
     */
    public int newLabel() {
        return ++label;
    }

    /**
     * Emits a label instruction.
     * 
     * @param id The label ID.
     */
    public void emitLabel(int id) {
        emit(OpCode.label, id);
    }

    /**
     * Emits an instruction with no operand.
     * 
     * @param opCode The OpCode.
     */
    public void emit(OpCode opCode) {
        instructions.add(new Instruction(opCode));
    }

    /**
     * Emits an instruction with an operand.
     * 
     * @param opCode  The OpCode.
     * @param operand The operand.
     */
    public void emit(OpCode opCode, int operand) {
        instructions.add(new Instruction(opCode, operand));
    }

    /**
     * Writes the generated instructions to the output file (Output.j).
     * <p>
     * Includes the standard Jasmin header and footer.
     * </p>
     * 
     * @throws IOException If writing fails.
     */
    public void toJasmin() throws IOException {
        PrintWriter out = new PrintWriter(new FileWriter("Output.j"));
        String temp = "";
        temp = temp + "header: \n";
        temp = temp + ".class public Output \n";
        temp = temp + ".super java/lang/Object \n";
        temp = temp + "\n";
        temp = temp + ".method public <init>()V \n";
        temp = temp + " aload_0 \n";
        temp = temp + " invokespecial java/lang/Object/<init>()V \n";
        temp = temp + " return \n";
        temp = temp + ".end method \n";
        temp = temp + "\n";
        temp = temp + ".method public static main([Ljava/lang/String;)V \n";
        temp = temp + " .limit stack 100 \n";
        temp = temp + " .limit locals 100 \n";
        temp = temp + "\n";
        out.println(temp);
        out.flush();
        for (Instruction instr : instructions) {
            out.print(instr.toJasmin());
            out.flush();
        }
        out.println(" return \n");
        out.println(".end method \n");
        out.close();
    }
}
