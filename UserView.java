package eventmanagement.java;
import java.util.List;
public class UserView {
     
	 public void displayUserDetails(User user) {
		 if (user == null) {
		        System.out.println("User details not available.");
		        return;
		    }
	        System.out.println("\nUser Details:");
	        System.out.println("User ID: " + user.getUserId());
	        System.out.println("Name: " + user.getUserName());
	        System.out.println("Role: " + user.getRole());

	      
	        List<Event> events = user.getRegisteredEvents();
	        if (events.isEmpty()) {
	            System.out.println("No registered events.");
	        } else {
	            System.out.println("Registered Events:");
	            for (Event event : events) {
	                System.out.println("- " + event.getEventName() + " (" + event.getEventDate() + ")");
	            }
	        }
	    }
	 
	 public void showMessage(String message) {
	        System.out.println("\n" + message);
	    }
}
