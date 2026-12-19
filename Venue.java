/* Abstract base class representing a campus venue. */
public abstract class Venue {
    private String name;
    private int Capacity;

    public Venue(String name, int capacity) {
        this.name = name;
        this.Capacity = capacity;
    }

    public String getName()     { return this.name; }
    public int getCapacity()    { return this.Capacity; }

    /** Returns venue-specific details (type, features, etc.). */
    public abstract String getInfo();
}
