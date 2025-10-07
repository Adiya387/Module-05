package module05Prac.report;

public class PdfReportBuilder implements IReportBuilder {
    private final Report r = new Report();

    @Override public void setHeader(String header) { r.header = header; }
    @Override public void setContent(String content) { r.content = content; }
    @Override public void setFooter(String footer) { r.footer = footer; }
    @Override public void addSection(String name, String body) { r.addSection(name, body); }
    @Override public void setStyle(ReportStyle style) { r.style = style != null ? style : new ReportStyle(); }
    @Override public Report getReport() { return r; }

    public void exportStub(String path) {
        String msg = "*** PDF (stub) ***\nПодключите iText/OpenPDF для реального PDF.\n\n";
        r.exportToFile(path, msg + r.toPlainText());
    }
}
