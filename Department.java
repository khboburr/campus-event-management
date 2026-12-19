/** Represents a university department that can sponsor campus events. */
public class Department {
    private String name;
    private String Person; // responsible person / manager

    public Department(String name, String responsiblePerson) {
        this.name = name;
        this.Person = responsiblePerson;
    }

    public String getName() { return name; }

    public String getInfo() {
        return name + " Manager: " + Person;
    }
}
