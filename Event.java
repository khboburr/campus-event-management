import java.time.LocalDateTime;

/** Abstract base class for all campus events. */
public abstract class Event {
    private String name;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private Venue venue;
    private Department sponsor;

    public Event(String name, LocalDateTime startDateTime, LocalDateTime endDateTime,
                 Venue venue, Department sponsor) {
        this.name          = name;
        this.startDateTime = startDateTime;
        this.endDateTime   = endDateTime;
        this.venue         = venue;
        this.sponsor       = sponsor;
    }

    public String          getName()          { return name; }
    public LocalDateTime   getStartDateTime() { return startDateTime; }
    public LocalDateTime   getEndDateTime()   { return endDateTime; }
    public Venue           getVenue()         { return venue; }
    public Department      getSponsor()       { return sponsor; }

    /** Prints a full summary of the event to stdout. */
    public void displayEvent() {
        System.out.println("Event: "           + name);
        System.out.println("Starts: "          + startDateTime);
        System.out.println("Ends: "            + endDateTime);
        System.out.println("Venue: "           + venue.getName() + " | Capacity: " + venue.getCapacity());
        System.out.println("Venue Specifics: " + venue.getInfo());
        System.out.println("Sponsor: "         + sponsor.getInfo());
        System.out.println("Event Specifics: " + getSpecificInfo());
    }

    /** Returns a short string describing the event-type-specific attribute. */
    public abstract String getSpecificInfo();
}