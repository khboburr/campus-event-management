import java.time.LocalDateTime;

/** An academic event (lecture, seminar, etc.) with a defined topic. */
public class AcademicEvent extends Event {
    private String topic;

    public AcademicEvent(String name, LocalDateTime start, LocalDateTime end,
                         Venue venue, Department sponsor, String topic) {
        super(name, start, end, venue, sponsor);
        this.topic = topic;
    }

    @Override
    public String getSpecificInfo() {
        return "Academic Topic: " + topic;
    }
}