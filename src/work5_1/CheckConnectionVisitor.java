package work5_1;

/**
 * CheckConnectionVisitor — демонстрація перевірки з'єднання.
 * Один з ConcreteVisitor.
 *
 * @author Закліковський Євген
 *
 */
class CheckConnectionVisitor implements NetworkVisitor {
    @Override
    public void visit(Cable cable) {
        System.out.println("CheckConnectionVisitor.visit(Cable): checking cable " + cable.getName());
        // Заглушка перевірки статусу
        System.out.println("  -> Cable " + cable.getName() + " status: OK (stub)");
    }

    @Override
    public void visit(Server server) {
        System.out.println("CheckConnectionVisitor.visit(Server): checking server " + server.getName());
        System.out.println("  -> Server " + server.getName() + " status: Responding (stub)");
    }

    @Override
    public void visit(Workstation workstation) {
        System.out.println("CheckConnectionVisitor.visit(Workstation): checking workstation " + workstation.getName());
        System.out.println("  -> Workstation " + workstation.getName() + " status: Idle (stub)");
    }

    @Override
    public void visit(Network network) {
        System.out.println("CheckConnectionVisitor.visit(Network): scanning network " + network.getName());
        for (NetworkElement child : network.getChildren()) {
            child.accept(this);
        }
    }
}
