package modul05Laba.builder;

public class ComputerDirector {
    private IComputerBuilder builder;

    public ComputerDirector(IComputerBuilder builder) {
        this.builder = builder;
    }

    public void setBuilder(IComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer construct() {
        builder.setCPU();
        builder.setRAM();
        builder.setStorage();
        builder.setGPU();
        builder.setOS();
        return builder.getComputer();
    }
}
