
package symboltable;

import java.util.ArrayList;
import java.util.List;

public class SymbolTable {

    private List<Symbol> symbols;

    public SymbolTable() {
        symbols = new ArrayList<>();
    }

    // Add a new symbol
    public void addSymbol(Symbol symbol) {
        symbols.add(symbol);
    }

    // Search by name
    public Symbol searchSymbol(String name) {
        for (Symbol symbol : symbols) {
            if (symbol.getName().equals(name)) {
                return symbol;
            }
        }
        return null;
    }

    // Search by name and scope
    public Symbol searchSymbol(String name, String scope) {
        for (Symbol symbol : symbols) {
            if (symbol.getName().equals(name)
                    && symbol.getScope().equals(scope)) {
                return symbol;
            }
        }
        return null;
    }

    // Modify by name
    public boolean modifySymbol(String name, Object newValue) {
        Symbol symbol = searchSymbol(name);

        if (symbol != null) {
            symbol.setValue(newValue);
            return true;
        }

        return false;
    }

    // Modify by name and scope
    public boolean modifySymbol(
            String name, String scope, Object newValue) {

        Symbol symbol = searchSymbol(name, scope);

        if (symbol != null) {
            symbol.setValue(newValue);
            return true;
        }

        return false;
    }

    // Get all symbols
    public List<Symbol> querySymbols() {
        return symbols;
    }




    // Query symbols by kind
    public List<Symbol> querySymbolsByKind(String kind) {
        List<Symbol> result = new ArrayList<>();

        for (Symbol symbol : symbols) {
            if (symbol.getKind().equals(kind)) {
                result.add(symbol);
            }
        }

        return result;
    }

    // Query symbols by scope
    public List<Symbol> querySymbolsByScope(String scope) {
        List<Symbol> result = new ArrayList<>();

        for (Symbol symbol : symbols) {
            if (symbol.getScope().equals(scope)) {
                result.add(symbol);
            }
        }

        return result;
    }

}
