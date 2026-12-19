import java.time.LocalDateTime;

/** A sporting event, storing the names of the competing teams. */
public class SportsEvent extends Event {
    private String teams;

    public SportsEvent(String name, LocalDateTime start, LocalDateTime end,
                       Venue venue, Department sponsor, String teams) {
        super(name, start, end, venue, sponsor);
        this.teams = teams;
    }

    @Override
    public String getSpecificInfo() {
        return "Teams playing: " + teams;
    }
}
