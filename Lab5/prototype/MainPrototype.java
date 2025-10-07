package modul05Laba.prototype;

public class MainPrototype {
    public static void main(String[] args) {
        //базовый прототип документа
        Document base = new Document("Report v1", "Base content");
        base.addSection(new Section("Intro", "Hello"));
        base.addImage(new ImageItem("https://example.com/logo.png"));

        // регистрируем прототип
        DocumentManager dm = new DocumentManager();
        dm.register("baseReport", base);

        // создаём клон и модифицируем его оригинал не должен измениться
        Document clone = dm.createFrom("baseReport");
        clone.setTitle("Report v2 (clone)");
        clone.addSection(new Section("Conclusion", "All good"));
        clone.getImages().get(0).setUrl("https://example.com/logo-dark.png");

        System.out.println("Оригинал: " + base);
        System.out.println("Клон    : " + clone);
    }
}
