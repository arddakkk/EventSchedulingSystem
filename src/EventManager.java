import java.util.ArrayList;
import java.util.Comparator;

public class EventManager {

    private ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event event) {
        events.add(event);
    }

    public void displayAllEvents() {
        for (Event event : events) {
            System.out.println(event);
        }
    }

    public void searchEvent(String name) {
        for (Event event : events) {
            if (event.getName().equalsIgnoreCase(name)) {
                System.out.println(event);
            }
        }
    }

    public void sortEventsByName() {
        events.sort(Comparator.comparing(Event::getName));
    }

    public void filterEventsByDate(String date) {
        for (Event event : events) {
            if (event.getDate().equals(date)) {
                System.out.println(event);
            }
        }
    }
}