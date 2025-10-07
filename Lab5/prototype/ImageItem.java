package modul05Laba.prototype;

public class ImageItem implements Prototype<ImageItem> {
    private String url;

    public ImageItem(String url) { this.url = url; }

    public String getUrl() { return url; }
    public void setUrl(String u) { url = u; }

    @Override
    public ImageItem clone() {
        return new ImageItem(url);
    }

    @Override
    public String toString() {
        return "Image{url='" + url + "'}";
    }
}
