package work5_1;

/**Імітація кабелю
 *
 * @author Закліковський Євген
 *
 */
class Cable implements NetworkElement {
    private final String name;
    private final double lengthMeters;
    private final double unitPrice; // price per meter, наприклад

    public Cable(String name, double lengthMeters, double unitPrice) {
        this.name = name;
        this.lengthMeters = lengthMeters;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    /**
     * Бізнес-метод (заглушка): розрахунок вартості кабелю.
     * За умовою — заглушка, тому виводимо інформацію про виклик і повертаємо спрощене значення.
     */
    public double computeCost() {
        System.out.println("Business method computeCost(cable) called: name=" + name
                + ", length=" + lengthMeters + "m, unitPrice=" + unitPrice);
        // повертаємо простий розрахунок як приклад
        return lengthMeters * unitPrice;
    }

    @Override
    public void accept(NetworkVisitor visitor) {
        visitor.visit(this);
    }
}
