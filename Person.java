package eventmanagement.java;

public abstract class Person {
       protected int userId;
       protected String userName;
       
       public Person(int userId,String userName) {
    	   this.userId = userId;
    	   this.userName = userName;
       }
       
       public abstract String getRole();
       
       public int getUserId() {
    	   return userId;
       }
       
       public String getUserName() {
    	   return userName;
       }
}
