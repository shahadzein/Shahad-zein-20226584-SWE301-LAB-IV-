// Receives → analyzes → generates alerts → notifies doctor
public class HospitalSystem {
    String systemId;

    public HospitalSystem(String id) { systemId = id; }

    public void receiveData(Patient p, VitalSigns v) {
        if (v.hr > 100 || v.sys > 140 || v.dia > 90)
            notifyDoctor("Abnormal vital signs detected.");
        else
            System.out.println("Vitals normal.");
    }

    private void notifyDoctor(String alert) {
        Doctor d = new Doctor("Aydin", 45, "D01", "aydin@mail", "Cardiology");
        d.reviewAlert(alert);
        d.sendRecommendation();
        d.scheduleFollowUp();
    }
}
