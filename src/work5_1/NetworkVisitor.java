package work5_1;

/**
 * Визначає набір методів відвідувача, кожен з яких відповідає певній операції.
 *
 * @author Закліковський Євген
 */


interface NetworkVisitor {
    void visit(Cable cable);

    void visit(Server server);

    void visit(Workstation workstation);

    void visit(Network network);
}
