package work5_1;

/**
 * CostCalculator — приклад операції "розрахунок кошторису".
 * Один з ConcreteVisitor
 *
 * @author Закліковський Євген
 *
 */
class CostCalculator implements NetworkVisitor {
    private double totalCost = 0.0;

    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public void visit(Cable cable) {
        System.out.println("CostCalculator.visit(Cable): visiting " + cable.getName());
        // Виклик бізнес-методу елемента (заглушка)
        double cost = cable.computeCost();
        System.out.printf("  -> Added cable cost: %.2f\n", cost);
        totalCost += cost;
    }

    @Override
    public void visit(Server server) {
        System.out.println("CostCalculator.visit(Server): visiting " + server.getName());
        double cost = server.computeCost();
        System.out.printf("  -> Added server cost: %.2f\n", cost);
        totalCost += cost;
    }

    @Override
    public void visit(Workstation workstation) {
        System.out.println("CostCalculator.visit(Workstation): visiting " + workstation.getName());
        double cost = workstation.computeCost();
        System.out.printf("  -> Added workstation cost: %.2f\n", cost);
        totalCost += cost;
    }

    @Override
    public void visit(Network network) {
        System.out.println("CostCalculator.visit(Network): entering network " + network.getName());
        // Для комплексу — обходимо дочірні елементи (тут здійснюється traversal)
        for (NetworkElement child : network.getChildren()) {
            child.accept(this); // рекурсивно обробляємо
        }
        System.out.println("CostCalculator.visit(Network): leaving network " + network.getName());
    }
}