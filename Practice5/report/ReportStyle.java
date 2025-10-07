package module05Prac.report;

public class ReportStyle {
    public String bgColor = "#FFFFFF";
    public String fontColor = "#000000";
    public int fontSize = 14;

    public ReportStyle() {}
    public ReportStyle(String bg, String font, int size) {
        this.bgColor = bg;
        this.fontColor = font;
        this.fontSize = size;
    }
}
