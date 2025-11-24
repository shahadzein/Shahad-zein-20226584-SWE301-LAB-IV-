//Base class for shared attributes 
public class Person {
    protected String name, id, contact;
    protected int age;

    public Person(String name, int age, String id, String contact) {
        this.name = name; this.age = age; this.id = id; this.contact = contact;
    }
}
