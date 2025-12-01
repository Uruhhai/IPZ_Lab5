package work5_2;

/**
 * Представляє один HTTP-запит з URL-адресою, методом, пріоритетом та ідентифікатором.
 * Цей об'єкт зберігається всередині RequestQueue та обробляється за допомогою команд.
 *
 * @author Закліковський Євген
 *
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
