import java.time.LocalDateTime;

/** A religious event led by a named speaker. */
public class ReligiousEvent extends Event {
    private String speakerName;

    public ReligiousEvent(String name, LocalDateTime start, LocalDateTime end,
                          Venue venue, Department sponsor, String speakerName) {
        super(name, start, end, venue, sponsor);
        this.speakerName = speakerName;
    }

    @Override
    public String getSpecificInfo() {
        return "Speaker: " + speakerName;
    }
}
