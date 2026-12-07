/** Receiver: nơi thực sự thực hiện các thao tác (di chuyển, tấn công, kỹ năng). */
public class GameCharacter {
    private static final int SKILL_COST = 20;
    private static final int SKILL_MULTIPLIER = 2;

    private String name;
    private int x;
    private int y;
    private int hp;
    private int mana;
    private int attackPower;

    public GameCharacter(String name, int x, int y, int hp, int mana, int attackPower) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.hp = hp;
        this.mana = mana;
        this.attackPower = attackPower;
    }

    /** Di chuyển tới tọa độ (x, y). */
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("    " + name + " di chuyen toi (" + x + "," + y + ")");
    }

    /** Tấn công mục tiêu bằng sức mạnh cơ bản. */
    public void attack(GameCharacter target) {
        target.setHP(target.getHP() - attackPower);
        System.out.println("    " + name + " tan cong " + target.name + ", gay " + attackPower + " sat thuong");
    }

    /** Dùng kỹ năng: tốn mana, gây sát thương gấp đôi. */
    public void useSkill(GameCharacter target) {
        if (mana < SKILL_COST) {
            System.out.println("    " + name + " khong du mana de dung ky nang");
            return;
        }
        mana -= SKILL_COST;
        int damage = attackPower * SKILL_MULTIPLIER;
        target.setHP(target.getHP() - damage);
        System.out.println("    " + name + " dung ky nang len " + target.name + ", gay " + damage + " sat thuong (-" + SKILL_COST + " mana)");
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getHP() { return hp; }
    public int getMana() { return mana; }

    public void setHP(int hp) { this.hp = Math.max(0, hp); }
    public void setMana(int mana) { this.mana = mana; }

    @Override
    public String toString() {
        return name + "[pos=(" + x + "," + y + "), hp=" + hp + ", mana=" + mana + "]";
    }
}
