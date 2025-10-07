package modul05Laba.prototype;

public class Section implements Prototype<Section> {
    private String title;
    private String text;

    public Section(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public String getTitle() { return title; }
    public String getText()  { return text;  }
    public void setTitle(String t) { title = t; }
    public void setText(String t)  { text = t; }

    @Override
    public Section clone() {
        return new Section(title, text); // простая глубокая копия для value-полей
    }

    @Override
    public String toString() {
        return "Section{title='" + title + "'}";
    }
}
