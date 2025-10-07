package module05Prac.gameproto;

public class Skill implements Prototype<Skill> {
    private String name;
    private String kind;
    private int power;

    public Skill(String name, String kind, int power) {
        this.name = name; this.kind = kind; this.power = power;
    }

    public String getName() { return name; }
    public String getKind() { return kind; }
    public int getPower() { return power; }
    public void setPower(int p) { power = p; }

    @Override
    public Skill clone() { return new Skill(name, kind, power); }

    @Override
    public String toString() { return "Skill{name='" + name + "', kind=" + kind + ", power=" + power + "}"; }
}
