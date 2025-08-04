package eventmanagement.java;
import java.util.List;
public class EventView {
	
	public void displayEventDetails(Event event) {
        System.out.println("\nEvent Details:");
        System.out.println("Event ID: " + event.getEventId());
        System.out.println("Name: " + event.getEventName());
        System.out.println("Date: " + event.getEventDate());
        System.out.println("Location: " + event.getEventLocation());
        System.out.println("Max Attendees: " + event.getRegisteredUsers().size() + "/" + event.getRegisteredUsers().size());
    }
	
	 public void displayAllEvents(List<Event> events) {
	        System.out.println("\nAvailable Events:");
	        if (events.isEmpty()) {
	            System.out.println("No events available.");
	            return;
	        }
	        for (Event event : events) {
	            System.out.println("[" + event.getEventId() + "] " + event.getEventName() + " - " + event.getEventDate());
	        }
	    }
	 
	  public void showMessage(String message) {
	        System.out.println("\n" + message);
	    }
}
