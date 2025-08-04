package eventmanagement.java;
import java.util.ArrayList;
import java.util.List;

public class UserController {
	private List<User> userList; 
    private UserView userView;
    
    public UserController() {
        this.userList = new ArrayList<>();
        this.userView = new UserView();
    }
    
    public void addUser(int userId, String userName) {
        User user = new User(userId, userName);
        userList.add(user);
        userView.showMessage("User added successfully: " + userName);
    }
    
    public void showUserDetails(int userId) {
        User user = getUserById(userId);
        if (user != null) {
            userView.displayUserDetails(user);
        } else {
            userView.showMessage("User not found!");
        }
    }
    
    public User getUserById(int userId) {
        for (User user : userList) {
            if (user.getUserId() == userId) {
                return user;
            }
        }
        return null;
    }
}
