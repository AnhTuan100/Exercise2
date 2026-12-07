/** ConcreteCommand: lệnh tấn công. */
public class AttackCommand implements Command {
    private GameCharacter receiver;
    private GameCharacter target;
    private int oldTargetHP;

    public AttackCommand(GameCharacter receiver, GameCharacter target) {
        this.receiver = receiver;
        this.target = target;
    }

    @Override
    public void execute() {
        oldTargetHP = target.getHP();   // lưu máu cũ của mục tiêu
        receiver.attack(target);
    }

    @Override
    public void undo() {
        target.setHP(oldTargetHP);
        System.out.println("    Khoi phuc hp muc tieu ve " + oldTargetHP);
    }
}
