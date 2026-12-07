/** Command: giao diện chung cho mọi thao tác của nhân vật. */
public interface Command {
    void execute();
    void undo();
}
