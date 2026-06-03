package Problem1_Adapter;

public class LabCAdapter implements PatientReport {
    private ExternalLabC labC;

    public LabCAdapter(ExternalLabC labC) {
        this.labC = labC;
    }

    @Override
    public String getPatientReport() {
        return labC.retrieveDiagnostics();
    }
}
