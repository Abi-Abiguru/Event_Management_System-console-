package eventmanagement.java;
import java.util.ArrayList;
import java.util.List;
public class Event {
    
	private int eventId;
	private String eventName;
	private String eventDate;
	private String eventLocation;
	private int maxAttendees;
	private List<User> registeredUsers;
	
	public Event(int eventId, String eventName, String eventDate, String eventLocation, int maxAttendees) {
		    this.eventId = eventId;
	        this.eventName = eventName;
	        this.eventDate = eventDate;
	        this.eventLocation = eventLocation;
	        this.maxAttendees = maxAttendees;
	        this.registeredUsers = new ArrayList<>();
	}
     
	public boolean registerUser(User user) {
		if(registeredUsers.size() < maxAttendees) {
			registeredUsers.add(user);
			user.registerForEvent(this);
			return true;
		}
		return false;
	}
	public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getEventLocation() {
        return eventLocation;
    }

    public List<User> getRegisteredUsers() {
        return registeredUsers;
    }
}
