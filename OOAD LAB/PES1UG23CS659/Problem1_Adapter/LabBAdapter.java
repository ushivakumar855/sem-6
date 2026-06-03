package Problem1_Adapter;

public class LabBAdapter implements PatientReport {
    private ExternalLabB labB;

    public LabBAdapter(ExternalLabB labB) {
        this.labB = labB;
    }

    @Override
    public String getPatientReport() {
        return labB.fetchLabResults();
    }
}
