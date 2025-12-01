package work5_1;

/**
 * Прийняти відвідувача.
 * Елемент не знає, яку саме дію виконує відвідувач.
 *
 * @author Закліковський Євген
 */

interface NetworkElement {

    void accept(NetworkVisitor visitor);

    String getName();
}