package modul05Laba.builder;

public class OfficeComputerBuilder implements IComputerBuilder {
    private final Computer pc = new Computer();

    @Override public void setCPU()     { pc.CPU = "Intel i3"; }
    @Override public void setRAM()     { pc.RAM = "8GB"; }
    @Override public void setStorage() { pc.Storage = "1TB HDD"; }
    @Override public void setGPU()     { pc.GPU = "Integrated"; }
    @Override public void setOS()      { pc.OS = "Windows 10"; }

    @Override public Computer getComputer() { return pc; }
}
