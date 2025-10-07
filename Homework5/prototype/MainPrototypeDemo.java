package module05homework.prototype;

public class MainPrototypeDemo {
    public static void main(String[] args) {
        System.out.println("=== Prototype (Прототип) — демо ===");

        Order baseOrder = new Order();
        baseOrder.addItem(new Product("Laptop", 1500.0, 1));
        baseOrder.addItem(new Product("Mouse", 25.0, 2));
        baseOrder.setShippingCost(20.0);
        baseOrder.addDiscount(new Discount("Welcome coupon", 5, true));
        baseOrder.setPaymentMethod("Card");

        Order orderForClientA = baseOrder.clone();
        orderForClientA.getItems().get(0).setQuantity(2);
        orderForClientA.setPaymentMethod("Cash");
        orderForClientA.addDiscount(new Discount("VIP fixed", 50.0, false)); // фикс -50

        // Ещё один клон с другими изменениями
        Order orderForClientB = baseOrder.clone();
        orderForClientB.getItems().get(1).setQuantity(4);  // 4 мышки
        orderForClientB.setShippingCost(35.0);
        orderForClientB.addDiscount(new Discount("Autumn sale", 10.0, true));

        // Проверяем, что оригинал не изменился
        System.out.println("--- BASE ORDER (prototype) ---");
        System.out.println(baseOrder);

        System.out.println("--- ORDER for Client A (clone) ---");
        System.out.println(orderForClientA);

        System.out.println("--- ORDER for Client B (clone) ---");
        System.out.println(orderForClientB);

        System.out.println("=== Конец демо Prototype ===");
    }
}
