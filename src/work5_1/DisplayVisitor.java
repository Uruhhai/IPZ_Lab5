package work5_1;

/**
 * DisplayVisitor — приклад, що виводить структуру мережі.
 * Один з ConcreteVisitor
 *
 * @author Закліковський Євген
 *
 */
class DisplayVisitor implements NetworkVisitor {
    private int indent = 0;

    private void printIndent() {
        for (int i = 0; i < indent; i++) System.out.print("  ");
    }

    @Override
    public void visit(Cable cable) {
        printIndent();
        System.out.println("- Cable: " + cable.getName() + " (length=" + cable.getLengthMeters() + "m)");
    }

    @Override
    public void visit(Server server) {
        printIndent();
        System.out.println("- Server: " + server.getName());
    }

    @Override
    public void visit(Workstation workstation) {
        printIndent();
        System.out.println("- Workstation: " + workstation.getName());
    }

    @Override
    public void visit(Network network) {
        printIndent();
        System.out.println("+ Network: " + network.getName());
        indent++;
        for (NetworkElement child : network.getChildren()) {
            child.accept(this);
        }
        indent--;
    }
}