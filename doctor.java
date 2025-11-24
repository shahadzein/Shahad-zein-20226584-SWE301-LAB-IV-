// Doctor inherits from Person
public class Doctor extends Person {
    private String specialty;

    public Doctor(String n, int a, String id, String c, String s) {
        super(n, a, id, c);
        specialty = s;
    }

    public void reviewAlert(String msg) {
        System.out.println("Doctor reviewing alert: " + msg);
    }

    public void sendRecommendation() {
        System.out.println("Doctor: Recommendation sent.");
    }

    public void scheduleFollowUp() {
        System.out.println("Doctor: Follow-up scheduled.");
    }
}
