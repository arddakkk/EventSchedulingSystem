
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

        // Creating participants
        Participant participant1 = new Participant(
                "Ardak", 101, "ardak@gmail.com"
        );

        Participant participant2 = new Participant(
                "Alina", 102, "alina@gmail.com"
        );

        // Creating organizers
        Organizer organizer1 = new Organizer(
                "Alex", "AITU", "+77011234567"
        );

        Organizer organizer2 = new Organizer(
                "Diana", "Event Company", "+77017654321"
        );

        // Displaying event information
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
            System.out.println(event1.getName() + " has a larger capacity.");
        } else if (event1.getCapacity() < event2.getCapacity()) {
            System.out.println(event2.getName() + " has a larger capacity.");
        } else {
            System.out.println("Both events have the same capacity.");
        }
    }
}
