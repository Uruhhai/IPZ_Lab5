package work5_2;

/**
 * Command that removes a request from the queue.
 * Supports undo() that restores the removed request.
 */
public class RemoveRequestCommand implements Command {

    private final RequestQueue queue;
    private final HttpRequest request;
    private boolean removed = false;

    public RemoveRequestCommand(RequestQueue queue, HttpRequest request) {
        this.queue = queue;
        this.request = request;
    }

    @Override
    public void execute() {
        System.out.println("Executing RemoveRequestCommand for: " + request);
        queue.removeRequest(request);
        removed = true;
    }

    @Override
    public void undo() {
        if (removed) {
            System.out.println("Undo RemoveRequestCommand → return request to queue");
            queue.addRequest(request);
            removed = false;
        }
    }
}
