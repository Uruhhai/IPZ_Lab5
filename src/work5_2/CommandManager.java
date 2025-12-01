package work5_2;

import java.util.Stack;

/**
 * Invoker, який виконує команди та зберігає історію для скасування.
 *
 * @author Закліковський Євген
 *
 */
public class CommandManager {

    private final Stack<Command> history = new Stack<>();

    public void execute(Command cmd) {
        cmd.execute();
        history.push(cmd);
    }

    public void undoLast() {
        if (!history.isEmpty()) {
            System.out.println("CommandManager: undoLast()");
            Command cmd = history.pop();
            cmd.undo();
        } else {
            System.out.println("CommandManager: no commands to undo");
        }
    }
}
