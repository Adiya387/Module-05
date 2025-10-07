package module05Prac.report;

import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class Report {
    public String header;
    public String content;
    public String footer;
    public ReportStyle style = new ReportStyle();
    public final Map<String, String> sections = new LinkedHashMap<>();

    public void addSection(String title, String body) { sections.put(title, body); }

    public String toPlainText() {
        StringBuilder sb = new StringBuilder();
        if (header != null) sb.append("=== ").append(header).append(" ===\n\n");
        if (content != null) sb.append(content).append("\n\n");
        for (var e : sections.entrySet()) {
            sb.append("# ").append(e.getKey()).append("\n")
                    .append(e.getValue()).append("\n\n");
        }
        if (footer != null) sb.append("---\n").append(footer);
        return sb.toString();
    }

    public String toHtml() {
        StringBuilder sb = new StringBuilder();
        sb.append("<!doctype html><html><head><meta charset='utf-8'><title>")
                .append(header == null ? "Report" : header)
                .append("</title></head><body style='background:")
                .append(style.bgColor).append(";color:")
                .append(style.fontColor).append(";font-size:")
                .append(style.fontSize).append("px;'>");

        if (header != null) sb.append("<h1>").append(header).append("</h1>");
        if (content != null) sb.append("<p>").append(content).append("</p>");
        for (var e : sections.entrySet()) {
            sb.append("<h2>").append(e.getKey()).append("</h2>")
                    .append("<p>").append(e.getValue()).append("</p>");
        }
        if (footer != null) sb.append("<hr><small>").append(footer).append("</small>");
        sb.append("</body></html>");
        return sb.toString();
    }

    public void exportToFile(String path, String data) {
        try (FileWriter fw = new FileWriter(path)) {
            fw.write(data);
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }
}
