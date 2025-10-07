package module05homework.builder;

public class TextReportBuilder implements IReportBuilder {
    private Report report;

    public TextReportBuilder() {
        report = new Report();
    }

    @Override
    public IReportBuilder setHeader(String header) {
        report.setHeader(header);
        return this;
    }

    @Override
    public IReportBuilder setContent(String content) {
        report.setContent(content);
        return this;
    }

    @Override
    public IReportBuilder setFooter(String footer) {
        report.setFooter(footer);
        return this;
    }

    @Override
    public Report getReport() {
        return report;
    }
}
