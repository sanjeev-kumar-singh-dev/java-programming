package solid;
// Good: Separated responsibilities

//S - Single Responsibility Principle (SRP)
//Definition: A class should have only one reason to change,
//meaning it should have only one job.
//
class Report {
    public String getReportData() {
        return "Report Data";
    }
}

class ReportPrinter {
    public void print(Report report) {
        System.out.println("Printing " + report.getReportData());
    }
}

class ReportSaver {
    public void save(Report report) {
        System.out.println("Saving " + report.getReportData());
    }
}
