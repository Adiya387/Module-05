package modul05Laba.builder;

public class MainBuilder {
    public static void main(String[] args) {
        // Офисный компьютер
        ComputerDirector director = new ComputerDirector(new OfficeComputerBuilder());
        Computer officePC = director.construct();
        System.out.println(officePC);

        // Игровой компьютер
        director.setBuilder(new GamingComputerBuilder());
        Computer gamingPC = director.construct();
        System.out.println(gamingPC);
    }
}
