package Problem1_Adapter;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<PatientReport> reports = new ArrayList<>();

        reports.add(new LabAAdapter(new ExternalLabA()));
        reports.add(new LabBAdapter(new ExternalLabB()));
        reports.add(new LabCAdapter(new ExternalLabC()));

        for (PatientReport report : reports) {
            System.out.println(report.getPatientReport());
        }
    }
}
