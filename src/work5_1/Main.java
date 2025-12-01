package work5_1;

/**
 *
 * Демонстрація відпрацювання системи по моделі Visitor.
 *
 * @author Закліковський Євген
 */

/* ===== NetworkElement (абстракція для всіх елементів мережі) ===== */
public class Main {
    public static void main(String[] args) {
        // Створюємо кореневу мережу
        Network office = new Network("Office");

        // Додаємо сервер
        Server server1 = new Server("Server-1", 1500.0); // basePrice як приклад
        office.addElement(server1);

        // Додаємо робочі станції
        Workstation ws1 = new Workstation("WS-1", 500.0);
        Workstation ws2 = new Workstation("WS-2", 450.0);
        office.addElement(ws1);
        office.addElement(ws2);

        // Додаємо кабелі
        Cable cable1 = new Cable("Cable-1", 10.0, 5.0); // length=10, unitPrice=5 -> stub cost 50
        Cable cable2 = new Cable("Cable-2", 5.0, 5.0);
        office.addElement(cable1);
        office.addElement(cable2);

        // Підмережа (nested network)
        Network lab = new Network("Lab");
        Workstation labWs1 = new Workstation("Lab-WS-1", 400.0);
        Cable labCable = new Cable("Lab-Cable-1", 3.0, 6.0);
        lab.addElement(labWs1);
        lab.addElement(labCable);

        // Додаємо підмережу до головної мережі
        office.addElement(lab);

        // Демонструємо операцію: розрахунок кошторису
        System.out.println("=== Running CostCalculator visitor ===");
        CostCalculator costCalculator = new CostCalculator();
        office.accept(costCalculator);
        System.out.printf("Total estimated cost: %.2f\n\n", costCalculator.getTotalCost());

        // Демонструємо додавання нової операції (Display) без зміни класів елементів
        System.out.println("=== Running DisplayVisitor ===");
        DisplayVisitor displayVisitor = new DisplayVisitor();
        office.accept(displayVisitor);

        // Можна легко додати ще один відвідувач (наприклад CheckConnection) і виконати його
        System.out.println("\n=== Running CheckConnectionVisitor (demo) ===");
        CheckConnectionVisitor checkVisitor = new CheckConnectionVisitor();
        office.accept(checkVisitor);
    }
}