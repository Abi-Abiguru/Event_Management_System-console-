package eventmanagement.java;

public class Admin extends Person{

	public Admin(int userId, String userName) {
		super(userId, userName);
	}
	
	@Override
	public String getRole() {
		return "Admin";
	}

}
