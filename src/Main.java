
public class Main {
    public static void main(String[] args) {

        // Creating events
        Event event1 = new Event(
                "IT Conference",
                "25.12.2026",
                "Astana",
                150
        );

        Event event2 = new Event(
                "Music Festival",
                "28.12.2026",
                "Almaty",
                300
        );
        EventEntity entity = event1;
        System.out.println(entity.getDescription());
        // Creating participants
        Participant participant1 = new Participant(
                "Ardak", 101, "ardak@example.com"
        );

        Participant participant2 = new Participant(
                "Alina", 102, "alina@example.com"
        );

        // Creating organizers
        Organizer organizer1 = new Organizer(
                "Alex", "AITU", "+7 XXX XXX XX 01"
        );

        Organizer organizer2 = new Organizer(
                "Diana", "Event Company", "+7 XXX XXX XX 02"
        );

        // Displaying events
        System.out.println("===== EVENTS =====");
        event1.displayInfo();
        System.out.println();
        event2.displayInfo();

        // Displaying participants
        System.out.println("\n===== PARTICIPANTS =====");
        participant1.displayInfo();
        System.out.println();
        participant2.displayInfo();

        // Displaying organizers
        System.out.println("\n===== ORGANIZERS =====");
        organizer1.displayInfo();
        System.out.println();
        organizer2.displayInfo();

        // Comparing events
        System.out.println("\n===== EVENT COMPARISON =====");

        if (event1.getCapacity() > event2.getCapacity()) {
            System.out.println(event1.getName()
                    + " has a larger capacity.");
        } else if (event1.getCapacity() < event2.getCapacity()) {
            System.out.println(event2.getName()
                    + " has a larger capacity.");
        } else {
            System.out.println("Both events have the same capacity.");
        }

        // Comparing participants
        System.out.println("\n===== PARTICIPANT COMPARISON =====");

        if (participant1.getId() == participant2.getId()) {
            System.out.println("Participants have the same ID.");
        } else {
            System.out.println("Participants have different IDs.");
        }

        // Comparing organizers
        System.out.println("\n===== ORGANIZER COMPARISON =====");

        if (organizer1.getOrganization().equals(
                organizer2.getOrganization())) {
            System.out.println("Organizers represent the same organization.");
        } else {
            System.out.println("Organizers represent different organizations.");
        }

        // Demonstrating Event getter and setter
        System.out.println("\n===== UPDATING EVENT =====");

        System.out.println("Old capacity: " + event1.getCapacity());
        event1.setCapacity(200);
        System.out.println("New capacity: " + event1.getCapacity());

        // Demonstrating Participant getter and setter
        System.out.println("\n===== UPDATING PARTICIPANT =====");

        System.out.println("Old email: " + participant1.getEmail());
        participant1.setEmail("participant101@example.com");
        System.out.println("New email: " + participant1.getEmail());

        // Demonstrating Organizer getter and setter
        System.out.println("\n===== UPDATING ORGANIZER =====");

        System.out.println("Old organization: "
                + organizer1.getOrganization());
        organizer1.setOrganization("AITU Event Club");
        System.out.println("New organization: "
                + organizer1.getOrganization());
        // ASSIGNMENT 2

        EventManager manager = new EventManager();

// Adding existing events
        manager.addEvent(event1);
        manager.addEvent(event2);

// Display all events
        System.out.println("\n===== ALL EVENTS =====");
        manager.displayAllEvents();

// Search event
        System.out.println("\n===== SEARCH EVENT =====");
        manager.searchEvent("IT Conference");

// Sort events
        System.out.println("\n===== SORTED EVENTS =====");
        manager.sortEventsByName();
        manager.displayAllEvents();

// Filter events by date
        System.out.println("\n===== FILTERED EVENTS =====");
        manager.filterEventsByDate("25.12.2026");
    }
}
