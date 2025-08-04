package eventmanagement.java;
import java.util.ArrayList;
import java.util.List;

public class User extends Person {

	private List<Event> registeredEvents;
	
	public User(int userId, String userName) {
		super(userId, userName);
		this.registeredEvents = new ArrayList<>();
	}
	
	@Override
	public String getRole() {
		return "User";
	}
	
	public void registerForEvent(Event event) {
		registeredEvents.add(event);
	}
	
	public List<Event> getRegisteredEvents(){
		return registeredEvents;
	}

}
