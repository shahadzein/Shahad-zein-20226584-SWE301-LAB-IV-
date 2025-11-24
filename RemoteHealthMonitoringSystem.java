//  system interactions end-to-end
public class Main {
    public static void main(String[] args) {
        Patient p = new Patient("Leyla", 62, "P001", "leyla@mail", "Hypertension", "WBX");
        WearableDevice device = new WearableDevice("WBX", "DEV1");
        HospitalSystem hs = new HospitalSystem("NEU-H1");

        device.sendData(hs, p); // full UML-based workflow
    }
}
