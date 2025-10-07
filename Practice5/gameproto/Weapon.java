package module05Prac.gameproto;

public class Weapon implements Prototype<Weapon> {
    private String name;
    private int damage;

    public Weapon(String name, int damage) { this.name = name; this.damage = damage; }

    public String getName() { return name; }
    public int getDamage() { return damage; }
    public void setName(String n) { name = n; }
    public void setDamage(int d) { damage = d; }

    @Override
    public Weapon clone() { return new Weapon(name, damage); }

    @Override
    public String toString() { return "Weapon{name='" + name + "', dmg=" + damage + "}"; }
}
