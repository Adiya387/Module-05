package module05homework.builder;

public class Report {
    private String header;
    private String content;
    private String footer;

    public Report() {}

    public Report(String header, String content, String footer) {
        this.header = header;
        this.content = content;
        this.footer = footer;
    }

    public String getHeader() { return header; }
    public String getContent() { return content; }
    public String getFooter() { return footer; }

    public void setHeader(String header) { this.header = header; }
    public void setContent(String content) { this.content = content; }
    public void setFooter(String footer) { this.footer = footer; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (header != null && !header.isEmpty()) {
            sb.append(header).append("\n");
            sb.append("=".repeat(Math.max(header.length(), 3))).append("\n\n");
        }
        if (content != null && !content.isEmpty()) {
            sb.append(content).append("\n\n");
        }
        if (footer != null && !footer.isEmpty()) {
            sb.append("---\n").append(footer).append("\n");
        }
        return sb.toString();
    }
}
