// Associated with Patient, sends data to HospitalSystem
public class WearableDevice {
    String type, deviceId;

    public WearableDevice(String t, String id) {
        type = t; deviceId = id;
    }

    public VitalSigns collectData() {
        return new VitalSigns(110, 150, 95, 37.0); // simulated abnormal data
    }

    public void sendData(HospitalSystem h, Patient p) {
        h.receiveData(p, collectData());
    }
}
