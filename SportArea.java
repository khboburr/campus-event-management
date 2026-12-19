/** A venue specialised for a particular sport (e.g. Football, Basketball). */
public class SportArea extends Venue {
    private String sportType;

    public SportArea(String name, int capacity, String sportType) {
        super(name, capacity);
        this.sportType = sportType;
    }

    @Override
    public String getInfo() {
        return "Sport Area - Sport: " + sportType;
    }
}
