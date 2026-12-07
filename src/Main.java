/** Client: tạo Receiver, tạo các lệnh và giao cho Invoker. */
public class Main {
    public static void main(String[] args) {
        GameCharacter hero = new GameCharacter("Hero", 0, 0, 100, 50, 15);
        GameCharacter orc  = new GameCharacter("Orc", 5, 5, 100, 0, 10);
        GameController controller = new GameController();

        System.out.println("Ban dau : " + hero + " | " + orc);

        System.out.println("\n=== Thuc hien 3 lenh lien tiep ===");
        System.out.println("[1] Di chuyen");
        controller.executeCommand(new MoveCommand(hero, 3, 4));
        System.out.println("[2] Tan cong");
        controller.executeCommand(new AttackCommand(hero, orc));
        System.out.println("[3] Dung ky nang");
        controller.executeCommand(new SkillCommand(hero, orc));
        System.out.println("Sau 3 lenh: " + hero + " | " + orc);

        System.out.println("\n=== Undo lenh gan nhat (ky nang) ===");
        controller.undoLastCommand();
        System.out.println("Sau undo 1: " + hero + " | " + orc);

        System.out.println("\n=== Undo tiep (tan cong) ===");
        controller.undoLastCommand();
        System.out.println("Sau undo 2: " + hero + " | " + orc);

        System.out.println("\n=== Undo tiep (di chuyen) ===");
        controller.undoLastCommand();
        System.out.println("Sau undo 3: " + hero + " | " + orc);

        System.out.println("\n=== Undo khi lich su rong ===");
        controller.undoLastCommand();
    }
}
