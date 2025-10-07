package module05homework.prototype;

public class Discount implements ICloneable<Discount> {
    private String title;
    private double value;
    private boolean percent;

    public Discount(String title, double value, boolean percent) {
        this.title = title;
        this.value = value;
        this.percent = percent;
    }

    public String getTitle() { return title; }
    public double getValue() { return value; }
    public boolean isPercent() { return percent; }

    public void setTitle(String title) { this.title = title; }
    public void setValue(double value) { this.value = value; }
    public void setPercent(boolean percent) { this.percent = percent; }

    @Override
    public Discount clone() {
        return new Discount(title, value, percent);
    }

    @Override
    public String toString() {
        return title + " (" + (percent ? value + "%":"-" + value) + ")";
    }
}
