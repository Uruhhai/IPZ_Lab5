package work5_1;

/**Імітація робочої станції
 *
 * @author Закліковський Євген
 *
 */

class Workstation implements NetworkElement {
    private final String name;
    private final double basePrice;

    public Workstation(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    /**
     * Бізнес-метод (заглушка): оцінка вартості робочої станції.
     */
    public double computeCost() {
        System.out.println("Business method computeCost(workstation) called: name=" + name
                + ", basePrice=" + basePrice);
        return basePrice;
    }

    @Override
    public void accept(NetworkVisitor visitor) {
        visitor.visit(this);
    }
}