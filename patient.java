// Patient inherits from Person
public class Patient extends Person {
    private String condition, deviceType;

    public Patient(String n, int a, String id, String c, String cond, String dev) {
        super(n, a, id, c);
        this.condition = cond; this.deviceType = dev;
    }

    public String getDeviceType() { return deviceType; }
}
