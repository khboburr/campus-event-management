/** A venue representing a lecture hall, optionally equipped with a projector. */
public class LectureHall extends Venue {
    private boolean hasProjector;

    public LectureHall(String name, int capacity, boolean hasProjector) {
        super(name, capacity);
        this.hasProjector = hasProjector;
    }

    @Override
    public String getInfo() {
        return "Lecture Hall - Has Projector: " + hasProjector;
    }
}
