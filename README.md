# Campus Event Management System

A console application in Java for scheduling campus events. This is my ICS 108 course project at KFUPM.

## What it does

- **View all events**, with their venue, sponsoring department and type-specific details
- **Add an event:** enter its name, start and end date/time, venue, sponsoring department and type
- **Cancel an event** by name
- **Search for an event** by name
- **Save and load:** events are saved to `events_data.txt` on exit and loaded again on the next start

Input is validated: months, days (including leap years), hours and minutes must be in range, and the start must be before the end. The system **rejects double bookings**, so a venue can't host two events whose times overlap.

## Example

```
=== Campus Event Management System ===
1. View all Events
2. Add a new Event
3. Cancel an Event
4. Search for an Event
5. Exit
Choose an option: 2
Enter event name: Final Match
...
Event created successfully!

Choose an option: 2
Enter event name: Clash      (same venue, overlapping time)
...
Error: The venue is already booked for the selected time.
```

## Design

The project practises the main ideas of object-oriented programming: abstract classes, inheritance, polymorphism and encapsulation.

```mermaid
classDiagram
    class Event {
        <<abstract>>
        -String name
        -LocalDateTime startDateTime
        -LocalDateTime endDateTime
        +displayEvent()
        +getSpecificInfo()* String
    }
    class Venue {
        <<abstract>>
        -String name
        -int capacity
        +getInfo()* String
    }
    class Department {
        -String name
        +getInfo() String
    }
    Event --> Venue : held at
    Event --> Department : sponsored by
    Event <|-- SportsEvent
    Event <|-- SocialEvent
    Event <|-- ReligiousEvent
    Event <|-- AcademicEvent
    Venue <|-- SportArea
    Venue <|-- LectureHall
    Venue <|-- ConferenceHall
    Venue <|-- PublicSpace
```

- **`Event`** is abstract. Each event type adds its own detail and overrides `getSpecificInfo()`: teams for sports, dress code for social, speaker for religious, topic for academic.
- **`Venue`** is abstract. Each venue type overrides `getInfo()`: sport type, projector, number of microphones, indoor or outdoor.
- **`displayEvent()`** prints any event the same way. It calls `getSpecificInfo()` and `getInfo()`, so the right subclass method runs (polymorphism).
- **Saving and loading:** each event is written to a text file, then rebuilt as the correct subclass when the program starts.

## Run it

Requires Java 8 or newer.

```bash
javac *.java
java Main
```
