package work5_2;

/**
 * Command interface for performing actions on RequestQueue.
 * Supports execute() and undo().
 */
public interface Command {

    void execute();
    void undo();
}
