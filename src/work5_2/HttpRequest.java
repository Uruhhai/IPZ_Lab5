package work5_2;

/**
 * Represents a single HTTP request with URL, method, priority and ID.
 * This object is stored inside RequestQueue and manipulated via Commands.
 */
public class HttpRequest {
    private final String id;
    private String url;
    private String method;
    private int priority;

    public HttpRequest(String id, String url, String method, int priority) {
        this.id = id;
        this.url = url;
        this.method = method;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getMethod() {
        return method;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        System.out.println("HttpRequest: setPriority(" + priority + ")");
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "[ID=" + id + ", URL=" + url + ", METHOD=" + method + ", PRIORITY=" + priority + "]";
    }
}
