package module05homework.builder;

public class MainBuilderDemo {
    public static void main(String[] args) {
        System.out.println("=== Builder (Строитель) — демо ===");

        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder = new TextReportBuilder();
        Report textReport = director.constructReport(
                textBuilder,
                "Отчёт по продажам Q3",
                "Содержимое: продажи выросли на 12% к Q2.\nТоп-товары: A, B, C.",
                "Автор: Аналитический отдел"
        );
        System.out.println("--- TEXT REPORT ---");
        System.out.println(textReport.toString());

        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        Report htmlReport = director.constructReport(
                htmlBuilder,
                "Sales Report Q3",
                "Content: +12% quarter-over-quarter. Top SKUs: A, B, C.",
                "Author: BI Team"
        );
        System.out.println("--- HTML REPORT (поля как HTML-строки) ---");
        System.out.println(htmlReport.getHeader());
        System.out.println(htmlReport.getContent());
        System.out.println(htmlReport.getFooter());

        IReportBuilder shortTextBuilder = new TextReportBuilder();
        Report shortTextReport = director.constructShortReport(
                shortTextBuilder,
                "Короткий отчёт",
                "Только важные тезисы без подвала."
        );
        System.out.println("--- SHORT TEXT REPORT ---");
        System.out.println(shortTextReport.toString());

        shortTextReport.setFooter("Добавили подвал позже.");
        System.out.println("--- SHORT TEXT REPORT (после изменения) ---");
        System.out.println(shortTextReport.toString());

        System.out.println("=== Конец демо Builder ===");
    }
}
