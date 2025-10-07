package module05Prac.report;

public class MainReportDemo {
    public static void main(String[] args) {
        ReportDirector director = new ReportDirector();

        ReportStyle style1 = new ReportStyle("#ffffff", "#222222", 16);

        TextReportBuilder tb = new TextReportBuilder();
        Report txtReport = director.constructReport(tb, style1);
        txtReport.addSection("Динамика", "Эта секция добавлена из main.");
        txtReport.exportToFile("reports/report.txt", txtReport.toPlainText());
        System.out.println("Сохранён: reports/report.txt");

        ReportStyle style2 = new ReportStyle("#f7f7f7", "#111111", 18);
        HtmlReportBuilder hb = new HtmlReportBuilder();
        Report htmlReport = director.constructReport(hb, style2);
        htmlReport.addSection("Примечание", "HTML поддерживает стили (цвет, размер шрифта).");
        htmlReport.exportToFile("reports/report.html", htmlReport.toHtml());
        System.out.println("Сохранён: reports/report.html");

        PdfReportBuilder pb = new PdfReportBuilder();
        Report pdfReport = director.constructReport(pb, style1);
        pdfReport.addSection("PDF-заметка", "Это упрощённый экспорт без библиотеки PDF.");
        pb.exportStub("reports/report.pdf");
        System.out.println("Сохранён (stub): reports/report.pdf");

        System.out.println("Готово.");
    }
}
