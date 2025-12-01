package work5_1;

/**Імітація серверу
 *
 * @author Закліковський Євген
 *
 */

class Server implements NetworkElement {
    private final String name;
    private final double basePrice;

    public Server(String name, double basePrice) {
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
     * Бізнес-метод (заглушка): оцінка вартості сервера.
     */
    public double computeCost() {
        System.out.println("Business method computeCost(server) called: name=" + name
                + ", basePrice=" + basePrice);
        // повертаємо basePrice як приклад
        return basePrice;
    }

    @Override
    public void accept(NetworkVisitor visitor) {
        visitor.visit(this);
    }
}
