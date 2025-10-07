package modul05Laba.builder;

public class GamingComputerBuilder implements IComputerBuilder {
    private final Computer pc = new Computer();

    @Override public void setCPU()     { pc.CPU = "Intel i9"; }
    @Override public void setRAM()     { pc.RAM = "32GB"; }
    @Override public void setStorage() { pc.Storage = "1TB SSD"; }
    @Override public void setGPU()     { pc.GPU = "NVIDIA RTX 3080"; }
    @Override public void setOS()      { pc.OS = "Windows 11"; }

    @Override public Computer getComputer() { return pc; }
}
