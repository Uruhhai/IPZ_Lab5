package work5_2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Represents a queue of HTTP requests.
 * It does not know anything about Command operations.
 * All changes come from Command objects.
 */
public class RequestQueue {

    private final List<HttpRequest> queue = new ArrayList<>();

    public void addRequest(HttpRequest request) {
        System.out.println("RequestQueue: addRequest(" + request + ")");
        queue.add(request);
        reorder();
    }

    public void removeRequest(HttpRequest request) {
        System.out.println("RequestQueue: removeRequest(" + request + ")");
        queue.remove(request);
    }

    public void reorder() {
        System.out.println("RequestQueue: reorder() by priority");
        queue.sort(Comparator.comparingInt(HttpRequest::getPriority).reversed());
    }

    public List<HttpRequest> getAll() {
        return new ArrayList<>(queue);
    }

    public HttpRequest findById(String id) {
        return queue.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }

    public void display() {
        System.out.println("=== REQUEST QUEUE ===");
        queue.forEach(System.out::println);
        System.out.println("======================");
    }
}
