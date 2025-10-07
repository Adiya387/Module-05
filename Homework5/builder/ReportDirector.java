package module05homework.builder;

public class ReportDirector {

    public Report constructReport(IReportBuilder builder,
                                  String header,
                                  String content,
                                  String footer) {
        return builder
                .setHeader(header)
                .setContent(content)
                .setFooter(footer)
                .getReport();
    }

    public Report constructShortReport(IReportBuilder builder,
                                       String header,
                                       String content) {
        return builder
                .setHeader(header)
                .setContent(content)
                .setFooter("")
                .getReport();
    }
}
