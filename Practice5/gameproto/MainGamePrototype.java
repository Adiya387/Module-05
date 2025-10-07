package module05Prac.gameproto;

public class MainGamePrototype {
    public static void main(String[] args) {

        Character mage = new Character("Mage", 120, 8, 12, 30);
        mage.setWeapon(new Weapon("Staff", 15));
        mage.setArmor(new Armor("Cloth", 4));
        mage.addSkill(new Skill("Fireball", "Magic", 25));
        mage.addSkill(new Skill("Ice Lance", "Magic", 18));

        Character warrior = new Character("Warrior", 180, 20, 10, 6);
        warrior.setWeapon(new Weapon("Greatsword", 22));
        warrior.setArmor(new Armor("Plate", 15));
        warrior.addSkill(new Skill("Cleave", "Physical", 20));
        warrior.addSkill(new Skill("Shield Bash", "Physical", 12));

        // Регистрируем прототипы
        CharacterRegistry reg = new CharacterRegistry();
        reg.register("mage", mage);
        reg.register("warrior", warrior);

        // Создаём клон мага и модифицируем
        Character mage2 = reg.create("mage");
        mage2.getSkills().get(0).setPower(40); // усилили Fireball у клона
        mage2.setWeapon(new Weapon("Elder Staff", 20));

        // Создаём клон воина и модифицируем
        Character warrior2 = reg.create("warrior");
        warrior2.setArmor(new Armor("Shielded Plate", 20)); // другая броня у клона
        warrior2.addSkill(new Skill("War Cry", "Physical", 10));

        System.out.println("Оригинал mage : " + mage);
        System.out.println("Клон mage2    : " + mage2);
        System.out.println("Оригинал war  : " + warrior);
        System.out.println("Клон warrior2 : " + warrior2);
    }
}
