package module05homework.prototype;

import java.util.ArrayList;
import java.util.List;

public class Order implements ICloneable<Order> {
    private List<Product> items = new ArrayList<>();
    private List<Discount> discounts = new ArrayList<>();
    private double shippingCost;
    private String paymentMethod;

    public void addItem(Product p) {
        items.add(p);
    }

    public void addDiscount(Discount d) {
        discounts.add(d);
    }

    public void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public List<Product> getItems() { return items; }
    public List<Discount> getDiscounts() { return discounts; }
    public double getShippingCost() { return shippingCost; }
    public String getPaymentMethod() { return paymentMethod; }

    @Override
    public Order clone() {
        Order copy = new Order();
        for (Product p : items) {
            copy.addItem(p.clone());
        }
        for (Discount d : discounts) {
            copy.addDiscount(d.clone());
        }
        copy.setShippingCost(shippingCost);
        copy.setPaymentMethod(paymentMethod);
        return copy;
    }

    public double calculateTotal() {
        double subtotal = 0.0;
        for (Product p : items) {
            subtotal += p.getUnitPrice() * p.getQuantity();
        }
        double total = subtotal + shippingCost;

        for (Discount d : discounts) {
            if (!d.isPercent()) total -= d.getValue();
        }

        for (Discount d : discounts) {
            if (d.isPercent()) total -= total * (d.getValue() / 100.0);
        }
        return Math.max(total, 0.0);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Payment: ").append(paymentMethod).append("\n");
        sb.append("Items:\n");
        for (Product p : items) {
            sb.append(" - ").append(p).append("\n");
        }
        sb.append("Shipping: ").append(shippingCost).append("\n");
        if (!discounts.isEmpty()) {
            sb.append("Discounts:\n");
            for (Discount d : discounts) {
                sb.append(" - ").append(d).append("\n");
            }
        }
        sb.append("Total: ").append(String.format("%.2f", calculateTotal())).append("\n");
        return sb.toString();
    }
}
