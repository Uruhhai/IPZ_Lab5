package work5_2;

/**
 * Демонструє шаблон Command, застосований до черги HTTP-запитів.
 *
 * @author Закліковський Євген
 *
 */
public class Main {

    public static void main(String[] args) {

        RequestQueue queue = new RequestQueue();
        CommandManager manager = new CommandManager();

        // Create some sample requests
        HttpRequest r1 = new HttpRequest("1", "google.com", "GET", 1);
        HttpRequest r2 = new HttpRequest("2", "example.com", "POST", 3);
        HttpRequest r3 = new HttpRequest("3", "site.com", "GET", 2);

        queue.addRequest(r1);
        queue.addRequest(r2);
        queue.addRequest(r3);

        System.out.println("\nInitial queue:");
        queue.display();

        // === Remove a request ===
        Command removeCmd = new RemoveRequestCommand(queue, r1);
        manager.execute(removeCmd);

        System.out.println("\nQueue after removing r1:");
        queue.display();

        // Undo remove
        manager.undoLast();

        System.out.println("\nQueue after undo remove:");
        queue.display();

        // === Change priority ===
        Command changeCmd = new ChangePriorityCommand(queue, r3, 5);
        manager.execute(changeCmd);

        System.out.println("\nQueue after changing priority of r3:");
        queue.display();

        // Undo priority change
        manager.undoLast();

        System.out.println("\nQueue after undo priority change:");
        queue.display();
    }
}
