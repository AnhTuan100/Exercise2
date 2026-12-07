/** ConcreteCommand: lệnh sử dụng kỹ năng. */
public class SkillCommand implements Command {
    private GameCharacter receiver;
    private GameCharacter target;
    private int oldMana;
    private int oldTargetHP;

    public SkillCommand(GameCharacter receiver, GameCharacter target) {
        this.receiver = receiver;
        this.target = target;
    }

    @Override
    public void execute() {
        oldMana = receiver.getMana();   // lưu mana + máu cũ
        oldTargetHP = target.getHP();
        receiver.useSkill(target);
    }

    @Override
    public void undo() {
        receiver.setMana(oldMana);
        target.setHP(oldTargetHP);
        System.out.println("    Khoi phuc mana ve " + oldMana + ", hp muc tieu ve " + oldTargetHP);
    }
}
