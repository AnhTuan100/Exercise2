import java.util.Stack;

/** Invoker: nhận lệnh, thực thi, lưu lịch sử và hoàn tác lệnh gần nhất. */
public class GameController {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
        System.out.println("  -> Lich su: " + history.size() + " lenh");
    }

    public void undoLastCommand() {
        if (history.isEmpty()) {
            System.out.println("  Khong co lenh nao de hoan tac");
            return;
        }
        Command command = history.pop();
        command.undo();
        System.out.println("  -> Lich su con lai: " + history.size() + " lenh");
    }
}
