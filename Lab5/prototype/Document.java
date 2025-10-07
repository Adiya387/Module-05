package modul05Laba.prototype;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Document implements Prototype<Document> {
    private String title;
    private String content;
    private final List<Section> sections = new ArrayList<>();
    private final List<ImageItem> images = new ArrayList<>();

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public List<Section> getSections() { return sections; }
    public List<ImageItem> getImages() { return images; }

    public void setTitle(String t) { title = t; }
    public void setContent(String c) { content = c; }
    public void addSection(Section s) { sections.add(s); }
    public void addImage(ImageItem i) { images.add(i); }

    @Override
    public Document clone() {
        Document d = new Document(title, content);
        for (Section s : sections) d.addSection(s.clone());      // глубокая копия секций
        for (ImageItem i : images) d.addImage(i.clone());        // глубокая копия изображений
        return d;
    }

    @Override
    public String toString() {
        String ss = sections.stream().map(Object::toString).collect(Collectors.joining(", "));
        String ii = images.stream().map(Object::toString).collect(Collectors.joining(", "));
        return "Document{title='" + title + "', sections=[" + ss + "], images=[" + ii + "]}";
    }
}
