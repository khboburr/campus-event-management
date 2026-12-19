import java.time.LocalDateTime;

/** A social event with a specified dress code. */
public class SocialEvent extends Event {
    private String dressCode;

    public SocialEvent(String name, LocalDateTime start, LocalDateTime end,
                       Venue venue, Department sponsor, String dressCode) {
        super(name, start, end, venue, sponsor);
        this.dressCode = dressCode;
    }

    @Override
    public String getSpecificInfo() {
        return "Dress Code: " + dressCode;
    }
}
