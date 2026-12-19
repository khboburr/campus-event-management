/** A venue representing a conference hall with a fixed number of microphones. */
public class ConferenceHall extends Venue {
    private int numberOfMicrophones;

    public ConferenceHall(String name, int capacity, int numberOfMicrophones) {
        super(name, capacity);
        this.numberOfMicrophones = numberOfMicrophones;
    }

    @Override
    public String getInfo() {
        return "Conference Hall - Microphones: " + numberOfMicrophones;
    }
}