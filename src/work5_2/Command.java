package work5_2;

/**
 * Інтерфейс команд для виконання дій у RequestQueue.
 * Підтримує execute() та undo().
 *
 * @author Закліковський Євген
 *
 */

public interface Command {

    void execute();
    void undo();
}
