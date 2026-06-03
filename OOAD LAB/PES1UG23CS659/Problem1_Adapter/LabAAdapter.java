package Problem1_Adapter;

public class LabAAdapter implements PatientReport {
    private ExternalLabA labA;

    public LabAAdapter(ExternalLabA labA) {
        this.labA = labA;
    }

    @Override
    public String getPatientReport() {
        return labA.getBloodReport();
    }
}
