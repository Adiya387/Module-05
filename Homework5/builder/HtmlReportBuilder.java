package module05homework.builder;

public class HtmlReportBuilder implements IReportBuilder {
    private Report report;

    public HtmlReportBuilder() {
        report = new Report();
    }

    @Override
    public IReportBuilder setHeader(String header) {
        if (header == null) header = "";
        report.setHeader("<h1>" + escape(header) + "</h1>");
        return this;
    }

    @Override
    public IReportBuilder setContent(String content) {
        if (content == null) content = "";
        // заворачиваем абзацы в <p>
        report.setContent("<p>" + escape(content) + "</p>");
        return this;
    }

    @Override
    public IReportBuilder setFooter(String footer) {
        if (footer == null) footer = "";
        report.setFooter("<footer><small>" + escape(footer) + "</small></footer>");
        return this;
    }

    @Override
    public Report getReport() {
        return report;
    }

    private String escape(String s) {
        return s.replace("&","&amp;")
                .replace("<","&lt;")
                .replace(">","&gt;");
    }
}
