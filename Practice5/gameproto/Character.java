package module05Prac.gameproto;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Character implements Prototype<Character> {
    private String name;
    private int health, strength, agility, intellect;
    private Weapon weapon;
    private Armor armor;
    private final List<Skill> skills = new ArrayList<>();

    public Character(String name, int health, int strength, int agility, int intellect) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.intellect = intellect;
    }

    public void setWeapon(Weapon w) { weapon = w; }
    public void setArmor(Armor a) { armor = a; }
    public void addSkill(Skill s) { skills.add(s); }
    public List<Skill> getSkills() { return skills; }

    @Override
    public Character clone() {
        Character c = new Character(name, health, strength, agility, intellect);
        if (weapon != null) c.setWeapon(weapon.clone());
        if (armor != null) c.setArmor(armor.clone());
        for (Skill s : skills) c.addSkill(s.clone());
        return c;
    }

    @Override
    public String toString() {
        String skillsStr = skills.stream().map(Object::toString).collect(Collectors.joining(", "));
        return "Character{" +
                "name='" + name + '\'' +
                ", hp=" + health +
                ", str=" + strength +
                ", agi=" + agility +
                ", int=" + intellect +
                ", weapon=" + weapon +
                ", armor=" + armor +
                ", skills=[" + skillsStr + "]" +
                '}';
    }
}
