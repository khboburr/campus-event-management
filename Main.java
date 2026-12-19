import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

/** Entry point for the Campus Event Management System. */
public class Main {
    private static ArrayList<Event>      events      = new ArrayList<>();
    private static ArrayList<Venue>      venues      = new ArrayList<>();
    private static ArrayList<Department> departments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        setupInitialData();
        loadData(); // restore events persisted from a previous session

        boolean running = true;
        while (running) {
            System.out.println("\n=== Campus Event Management System ===");
            System.out.println("1. View all Events");
            System.out.println("2. Add a new Event");
            System.out.println("3. Cancel an Event");
            System.out.println("4. Search for an Event");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                viewEvents();
            } else if (choice.equals("2")) {
                addEventMenu();
            } else if (choice.equals("3")) {
                cancelEvent();
            } else if (choice.equals("4")) {
                searchEvent();
            } else if (choice.equals("5")) {
                saveData();
                System.out.println("Exiting System...");
                running = false;
            } else {
                System.out.println("Invalid option, try again.");
            }
        }
    }

    /** Populates the system with predefined venues and departments. */
    private static void setupInitialData() {
        venues.add(new SportArea("Stadium", 5000, "Football"));
        venues.add(new LectureHall("Building 24", 200, true));
        venues.add(new ConferenceHall("Auditorium", 1000, 10));
        venues.add(new PublicSpace("Mall", 3000, true));

        departments.add(new Department("CS Department", "Dr. Putu Raharja"));
        departments.add(new Department("Student Affairs", "Mr. Abulaziz Obeid"));
    }

    /* Prints all scheduled events, or a notice if none exist. */
    private static void viewEvents() {
        if (events.isEmpty()) {
            System.out.println("No events scheduled.");
            return;
        }
        for (Event event : events) {
            event.displayEvent();
        }
    }

    /* Interactive flow for collecting event details and creating a new Event. */
    private static void addEventMenu() {
        System.out.print("Enter event name: ");
        String name = scanner.nextLine();

        LocalDateTime start = readDateTime("start");
        LocalDateTime end   = readDateTime("end");

        if (start.isAfter(end) || start.isEqual(end)) {
            System.out.println("Error: Start time must be strictly before end time.");
            return;
        }

        // Venue selection
        System.out.println("Select a Venue:");
        for (int i = 0; i < venues.size(); i++) {
            System.out.println((i + 1) + ". " + venues.get(i).getName());
        }
        System.out.print("Choose an option: ");
        int venueIndex = Integer.parseInt(scanner.nextLine()) - 1;
        Venue selectedVenue = venues.get(venueIndex);

        // Conflict check: reject if the venue is already booked in that window
        if (isVenueFree(selectedVenue, start, end)) {
            System.out.println("Error: The venue is already booked for the selected time.");
            return;
        }

        // Department selection
        System.out.println("Select a Sponsoring Department:");
        for (int i = 0; i < departments.size(); i++) {
            System.out.println((i + 1) + ". " + departments.get(i).getInfo());
        }
        System.out.print("Choose an option: ");
        int deptIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        Department selectedDept = departments.get(deptIndex);

        // Event type selection
        System.out.println("Select Event Type:");
        System.out.println("1. Sports  2. Social  3. Religious  4. Academic");
        System.out.print("Choose an option: ");
        String typeChoice = scanner.nextLine();

        Event newEvent = null;

        if (typeChoice.equals("1")) {
            System.out.print("Enter teams playing: ");
            newEvent = new SportsEvent(name, start, end, selectedVenue, selectedDept, scanner.nextLine());
        } else if (typeChoice.equals("2")) {
            System.out.print("Enter dress code: ");
            newEvent = new SocialEvent(name, start, end, selectedVenue, selectedDept, scanner.nextLine());
        } else if (typeChoice.equals("3")) {
            System.out.print("Enter speaker name: ");
            newEvent = new ReligiousEvent(name, start, end, selectedVenue, selectedDept, scanner.nextLine());
        } else if (typeChoice.equals("4")) {
            System.out.print("Enter academic topic: ");
            newEvent = new AcademicEvent(name, start, end, selectedVenue, selectedDept, scanner.nextLine());
        }

        if (newEvent != null) {
            events.add(newEvent);
            System.out.println("Event created successfully!");
        }
    }

    /*
     * Reads a validated date/time from the user one field at a time.
     * label shown to the user ("start" or "end")
     */
    private static LocalDateTime readDateTime(String type) {
        System.out.println("Enter " + type + " date & time:");

        System.out.print("Year: ");
        int year = Integer.parseInt(scanner.nextLine());

        // Month:
        int month = 0;
        while (true) {
            System.out.print("Month (1-12): ");
            month = Integer.parseInt(scanner.nextLine());
            if (month >= 1 && month <= 12) break;
            System.out.println("Invalid month, try again.");
        }

        // Calculate max valid day for the given month/year (leap-year aware)
        int maxDays = 31;
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            maxDays = ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) ? 29 : 28;
        }

        int day = 0;
        while (true) {
            System.out.print("Day (1-" + maxDays + "): ");
            day = Integer.parseInt(scanner.nextLine());
            if (day >= 1 && day <= maxDays) break;
            System.out.println("Invalid day, try again.");
        }

        int hour = 0;
        while (true) {
            System.out.print("Hour (0-23): ");
            hour = Integer.parseInt(scanner.nextLine());
            if (hour >= 0 && hour <= 23) break;
            System.out.println("Invalid hour, try again.");
        }

        int minute = 0;
        while (true) {
            System.out.print("Minute (0-59): ");
            minute = Integer.parseInt(scanner.nextLine());
            if (minute >= 0 && minute <= 59) break;
            System.out.println("Invalid minute, try again.");
        }

        return LocalDateTime.of(year, month, day, hour, minute);
    }

    /*
     * Checks whether the given venue has a time-overlap with any existing event.
     * return true if there IS a conflict (venue is NOT free)
     */
    private static boolean isVenueFree(Venue venue, LocalDateTime newStart, LocalDateTime newEnd) {
        for (Event event : events) {
            if (event.getVenue().equals(venue)) {
                // Overlap condition: new event starts before existing ends AND ends after existing starts
                if (newStart.isBefore(event.getEndDateTime()) && newEnd.isAfter(event.getStartDateTime())) {
                    return true;
                }
            }
        }
        return false;
    }
/*A method to cancel an event*/
    private static void cancelEvent() {
        System.out.print("Enter the name of the event to cancel: ");
        String name = scanner.nextLine();

        boolean found = false;
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getName().equalsIgnoreCase(name)) {
                events.remove(i);
                System.out.println("Event cancelled successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Event not found.");
        }
    }
/*A method to search for an event*/
    private static void searchEvent() {
        System.out.print("Enter the name of the event to search: ");
        String name = scanner.nextLine();

        boolean found = false;
        for (Event event : events) {
            if (event.getName().equalsIgnoreCase(name)) {
                event.displayEvent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Event not found.");
        }
    }

    /*Persists all current events to "events_data.txt" for future sessions. */
    private static void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("events_data.txt"))) {
            for (Event event : events) {
                writer.println(event.getClass().getSimpleName());
                writer.println(event.getName());
                writer.println(event.getStartDateTime());
                writer.println(event.getEndDateTime());
                writer.println(event.getVenue().getName());
                writer.println(event.getSponsor().getName());
                // Store only the value portion of "Label: value"
                writer.println(event.getSpecificInfo().split(": ")[1]);
            }
        } catch (Exception e) {
            System.out.println("Error saving data to file!");
        }
    }

    /*Loads events from "events_data.txt" saved in a previous session. */
    private static void loadData() {
        File file = new File("events_data.txt");
        if (!file.exists()) return;

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String type = fileScanner.nextLine();
                String name  = fileScanner.nextLine();
                LocalDateTime start = LocalDateTime.parse(fileScanner.nextLine());
                LocalDateTime end = LocalDateTime.parse(fileScanner.nextLine());
                String venueName = fileScanner.nextLine();
                String deptName   = fileScanner.nextLine();
                String specificInfo = fileScanner.nextLine();

                // Match saved names back to in-memory objects
                Venue eventVenue = null;
                for (Venue v : venues)      { if (v.getName().equals(venueName)) eventVenue = v; }

                Department eventDept = null;
                for (Department d : departments) { if (d.getName().equals(deptName)) eventDept = d; }

                // Reconstruct the correct Event subtype
                if (type.equals("SportsEvent")) {
                    events.add(new SportsEvent(name, start, end, eventVenue, eventDept, specificInfo));
                } else if (type.equals("SocialEvent")) {
                    events.add(new SocialEvent(name, start, end, eventVenue, eventDept, specificInfo));
                } else if (type.equals("ReligiousEvent")) {
                    events.add(new ReligiousEvent(name, start, end, eventVenue, eventDept, specificInfo));
                } else if (type.equals("AcademicEvent")) {
                    events.add(new AcademicEvent(name, start, end, eventVenue, eventDept, specificInfo));
                }
            }
            System.out.println("Previous events loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error loading data from file.");
        }
    }
}