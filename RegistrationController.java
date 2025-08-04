package eventmanagement.java;

public class RegistrationController {
	
	private EventController eventController;
    private UserController userController;
    private EventView eventView;
    
    public RegistrationController(EventController eventController, UserController userController) {
        this.eventController = eventController;
        this.userController = userController;
        this.eventView = new EventView();
    }
    
    public void registerUserForEvent(int userId, int eventId) {
        User user = userController.getUserById(userId);
        Event event = eventController.getEventById(eventId);

        if (user == null) {
            eventView.showMessage("User not found!");
            return;
        }
        if (event == null) {
            eventView.showMessage("Event not found!");
            return;
        }

        if (event.registerUser(user)) {
            eventView.showMessage(user.getUserName() + " successfully registered for " + event.getEventName());
        } else {
            eventView.showMessage("Registration failed: Event is full.");
        }
    }
}
