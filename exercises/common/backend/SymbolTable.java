package exercises.common.backend;

import java.util.*;

/**
 * Symbol Table for keeping track of variables and their memory addresses.
 */
public class SymbolTable {
    Map<String, Integer> OffsetMap = new HashMap<String, Integer>();

    /**
     * Inserts a variable into the symbol table.
     * 
     * @param s       Variable name.
     * @param address Memory address (index).
     * @throws IllegalArgumentException If the address is already occupied by
     *                                  another variable.
     */
    public void insert(String s, int address) {
        if (!OffsetMap.containsValue(address))
            OffsetMap.put(s, address);
        else
            throw new IllegalArgumentException("Reference to a memory location already occupied by another variable");
    }

    /**
     * Looks up the address of a variable.
     * 
     * @param s Variable name.
     * @return Address or -1 if not found.
     */
    public int lookupAddress(String s) {
        if (OffsetMap.containsKey(s))
            return OffsetMap.get(s);
        else
            return -1;
    }
}
