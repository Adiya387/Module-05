package module05Prac.report;

public class ReportDirector {
    public Report constructReport(IReportBuilder b, ReportStyle style) {
        b.setStyle(style);
        b.setHeader("Итоговый отчёт");
        b.setContent("Это основной контент отчёта. Ниже — динамические разделы.");
        b.addSection("Раздел 1", "Данные по разделу 1.");
        b.addSection("Раздел 2", "Таблица/график (условно).");
        b.setFooter("© 2025 Учебный пример");
        return b.getReport();
    }
}
