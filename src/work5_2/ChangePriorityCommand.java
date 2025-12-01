package work5_2;

/**
 * Команда, яка змінює пріоритет певного HttpRequest.
 * undo() відновлює старий пріоритет.
 *
 * @author Закліковський Євген
 *
 */

public class ChangePriorityCommand implements Command {

    private final RequestQueue queue;
    private final HttpRequest request;
    private final int newPriority;
    private int oldPriority;

    public ChangePriorityCommand(RequestQueue queue, HttpRequest request, int newPriority) {
        this.queue = queue;
        this.request = request;
        this.newPriority = newPriority;
    }

    @Override
    public void execute() {
        System.out.println("Executing ChangePriorityCommand: " +
                "Request ID=" + request.getId() + ", newPriority=" + newPriority);

        oldPriority = request.getPriority();
        request.setPriority(newPriority);
        queue.reorder();
    }

    @Override
    public void undo() {
        System.out.println("Undo ChangePriorityCommand → restore old priority: " + oldPriority);
        request.setPriority(oldPriority);
        queue.reorder();
    }
}
