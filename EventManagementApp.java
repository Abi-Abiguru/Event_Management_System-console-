package eventmanagement.java;
import java.util.Scanner;
public class EventManagementApp {
      
    public static void main(String[] args) {
    	
        Scanner scanner = new Scanner(System.in);

      
        EventController eventController = new EventController();
        UserController userController = new UserController();
        RegistrationController registrationController = new RegistrationController(eventController, userController);

        while (true) {
            // Display menu options
            System.out.println("\n--- Event Management System ---");
            System.out.println("1. Add Event");
            System.out.println("2. View All Events");
            System.out.println("3. Add User");
            System.out.println("4. View User Details");
            System.out.println("5. Register User for Event");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choice) {
                case 1:
                    System.out.print("Enter Event ID: ");
                    int eventId = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter Event Name: ");
                    String eventName = scanner.nextLine();
                    System.out.print("Enter Event Date (YYYY-MM-DD): ");
                    String eventDate = scanner.nextLine();
                    System.out.print("Enter Event Location: ");
                    String eventLocation = scanner.nextLine();
                    System.out.print("Enter Max Attendees: ");
                    int maxAttendees = scanner.nextInt();
                    eventController.addEvent(eventId, eventName, eventDate, eventLocation, maxAttendees);
                    break;

                case 2:
                    eventController.showAllEvents();
                    break;

                case 3:
                  
                    System.out.print("Enter User ID: ");
                    int userId = scanner.nextInt();
                    scanner.nextLine(); 
                    System.out.print("Enter User Name: ");
                    String userName = scanner.nextLine();
                    userController.addUser(userId, userName);
                    break;

                case 4:
                  
                    System.out.print("Enter User ID: ");
                    int searchUserId = scanner.nextInt();
                    userController.showUserDetails(searchUserId);
                    break;

                case 5:
               
                    System.out.print("Enter User ID: ");
                    int regUserId = scanner.nextInt();
                    System.out.print("Enter Event ID: ");
                    int regEventId = scanner.nextInt();
                    registrationController.registerUserForEvent(regUserId, regEventId);
                    break;

                case 6:
                    
                    System.out.println("Exiting Event Management System...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
