package work5_1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Зберігає колекцію об'єктів елементів і надає інтерфейс для відвідувачів.
 *
 * @author Закліковський Євген
 *
 */
class Network implements NetworkElement {
    private final String name;
    private final List<NetworkElement> children = new ArrayList<>();

    public Network(String name) {
        this.name = name;
    }

    public void addElement(NetworkElement element) {
        System.out.println("Network.addElement called: network=" + name + ", adding=" + element.getName());
        children.add(element);
    }

    public void removeElement(NetworkElement element) {
        System.out.println("Network.removeElement called: network=" + name + ", removing=" + element.getName());
        children.remove(element);
    }

    public List<NetworkElement> getChildren() {
        return Collections.unmodifiableList(children);
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(NetworkVisitor visitor) {
        visitor.visit(this);
    }
}
