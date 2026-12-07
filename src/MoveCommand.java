/** ConcreteCommand: lệnh di chuyển. */
public class MoveCommand implements Command {
    private GameCharacter receiver;
    private int newX;
    private int newY;
    private int oldX;
    private int oldY;

    public MoveCommand(GameCharacter receiver, int newX, int newY) {
        this.receiver = receiver;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        oldX = receiver.getX();   // lưu vị trí cũ để undo
        oldY = receiver.getY();
        receiver.move(newX, newY);
    }

    @Override
    public void undo() {
        receiver.move(oldX, oldY);
    }
}
