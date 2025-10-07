package module05homework.prototype;

public class Product implements ICloneable<Product> {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    public void setName(String name) { this.name = name; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public Product clone() {
        return new Product(name, unitPrice, quantity);
    }

    @Override
    public String toString() {
        return name + " x" + quantity + " @ " + unitPrice;
    }
}
