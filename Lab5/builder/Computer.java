package modul05Laba.builder;

public class Computer {
    public String CPU;
    public String RAM;
    public String Storage;
    public String GPU;
    public String OS;

    @Override
    public String toString() {
        return "Компьютер: CPU - " + CPU +
                ", RAM - " + RAM +
                ", Накопитель - " + Storage +
                ", GPU - " + GPU +
                ", ОС - " + OS;
    }
}
