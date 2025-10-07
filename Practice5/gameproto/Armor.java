package module05Prac.gameproto;

public class Armor implements Prototype<Armor> {
    private String type;
    private int defense;

    public Armor(String type, int defense) { this.type = type; this.defense = defense; }

    public String getType() { return type; }
    public int getDefense() { return defense; }
    public void setType(String t) { type = t; }
    public void setDefense(int d) { defense = d; }

    @Override
    public Armor clone() { return new Armor(type, defense); }

    @Override
    public String toString() { return "Armor{type='" + type + "', def=" + defense + "}"; }
}
