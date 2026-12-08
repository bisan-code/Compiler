
package test;

import symboltable.Symbol;
import symboltable.SymbolTable;

public class SymbolTableTest {

    public static void main(String[] args) {

        SymbolTable table = new SymbolTable();

        // 1. Add symbols
        Symbol age = new Symbol(
            "age", "Field", "int", "TestClass", 5, 25
        );

        Symbol name = new Symbol(
            "name", "Field", "String", "TestClass", 6, "Ahmed"
        );

        Symbol id = new Symbol(
            "id", "Parameter", "int", "updateProduct", 10, null
        );

        table.addSymbol(age);
        table.addSymbol(name);
        table.addSymbol(id);

        // Add another symbol with the same name but different scope
Symbol parameterAge = new Symbol(
    "age", "Parameter", "int", "updateProduct", 10, null
);

table.addSymbol(parameterAge);

        System.out.println("=== All Symbols ===");

        for (Symbol symbol : table.querySymbols()) {
            System.out.println(
                symbol.getName() + " | " +
                symbol.getKind() + " | " +
                symbol.getType() + " | " +
                symbol.getScope() + " | " +
                symbol.getValue()
            );
        }

        // 2. Search for a symbol
        System.out.println("\n=== Search ===");

        Symbol found = table.searchSymbol("age");

        if (found != null) {
            System.out.println("Found: " + found.getName());
        } else {
            System.out.println("Symbol not found");
        }

        // 3. Modify a symbol
        System.out.println("\n=== Modify ===");

        boolean modified = table.modifySymbol("age", 30);

        System.out.println("Modified: " + modified);
        System.out.println("New age value: " +
            table.searchSymbol("age").getValue());

        // 4. Search for a missing symbol
        System.out.println("\n=== Missing Symbol ===");

        Symbol missing = table.searchSymbol("salary");

        System.out.println("Result: " + missing);




        // 5. Search by scope
System.out.println("\n=== Search by Scope ===");

Symbol fieldAge = table.searchSymbol("age", "TestClass");
Symbol methodAge = table.searchSymbol("age", "updateProduct");

System.out.println("Field age: " + fieldAge.getValue());
System.out.println("Parameter age: " + methodAge.getValue());

// 6. Modify by scope
System.out.println("\n=== Modify by Scope ===");

table.modifySymbol("age", "updateProduct", 50);

System.out.println("Field age: " +
    table.searchSymbol("age", "TestClass").getValue());

System.out.println("Parameter age: " +
    table.searchSymbol("age", "updateProduct").getValue());






// 7. Query symbols by kind
System.out.println("\n=== Query by Kind ===");

for (Symbol symbol : table.querySymbolsByKind("Field")) {
    System.out.println(symbol.getName() + " | " + symbol.getType());
}

// 8. Query symbols by scope
System.out.println("\n=== Query by Scope ===");

for (Symbol symbol : table.querySymbolsByScope("updateProduct")) {
    System.out.println(symbol.getName() + " | " + symbol.getKind());
}

    }

    
}
