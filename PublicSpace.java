/** A venue representing an open public space (indoor or outdoor). */
public class PublicSpace extends Venue {
    private boolean Out; // true = outdoor

    public PublicSpace(String name, int capacity, boolean Out) {
        super(name, capacity);
        this.Out = Out;
    }

    @Override
    public String getInfo() {
        return "Public Space - Is outdoor: " + Out;
    }
}