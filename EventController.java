package eventmanagement.java;
import java.util.ArrayList;
import java.util.List;

public class EventController {
	private List<Event> eventList; 
    private EventView eventView; 
    
    public EventController() {
        this.eventList = new ArrayList<>();
        this.eventView = new EventView();
    }
    
    public void addEvent(int eventId, String eventName, String eventDate, String eventLocation, int maxAttendees) {
        Event event = new Event(eventId, eventName, eventDate, eventLocation, maxAttendees);
        eventList.add(event);
        eventView.showMessage("Event added successfully: " + eventName);
    }
    
    public void showAllEvents() {
        eventView.displayAllEvents(eventList);
    }
    
    public Event getEventById(int eventId) {
        for (Event event : eventList) {
            if (event.getEventId() == eventId) {
                return event;
            }
        }
        return null;
    }
}
