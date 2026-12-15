
import java.util.Arrays;

class Event {
    String name;

    Event(String name) {
        this.name = name;
    }
}

public class EventQueue {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
            new Event("Event1"),
            new Event("Event2"),
            new Event("Event3")
        };

        Event[] expanded = growQueue(current, 6);

        for (int i = 0; i < expanded.length; i++) {
            if (expanded[i] != null) {
                System.out.println(expanded[i].name);
            } else {
                System.out.println("null");
            }
        }
    }
}

