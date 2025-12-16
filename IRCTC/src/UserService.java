import java.util.HashMap;
import java.util.Map;

public class UserService {
   /// username ----> user

   ///  UserRegister
   private Map<String,User> userMap=new HashMap<>();
    private User currentUser = null;

    public boolean registerUser(String username,String password,String fullName,String phone)
    {

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username is mandatory");
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            System.out.println("Password is mandatory");
            return false;
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Full Name is mandatory");
            return false;
        }

        if (phone == null || phone.trim().isEmpty()) {
            System.out.println("Phone number is mandatory");
            return false;
        }


        if(userMap.containsKey(username))
        {
            System.out.println("Username already taken, Please choose another");
            return false;
        }


           User user=new User(username,password,fullName,phone);
           userMap.put(username,user);
           System.out.println("Registration Successful!");
           return true;

    }
   /// LoginUser
    public boolean loginUser(String userName, String password) {
        if(!userMap.containsKey(userName)){
            System.out.println("No User Found with this username");
            return false;
        }

        User user = userMap.get(userName);
        if(!user.getPassword().equals(password)){
            System.out.println("Incorrect Password.");
            return false;
        }

        currentUser = user;
        System.out.println("Login Successful!" +  currentUser.getFullName()+ "!");
        return true;
    }

   ///LogOut User

   public void logoutUser() {
       if(currentUser != null){
           System.out.println("Logout Successful!"+currentUser.getFullName());
       }
       currentUser = null;
   }

   /// GetUser

    public User getCurrentUser() {
        return currentUser;
    }

    /// check isLoggedIn
    public boolean isLoggedIn()
    {
        return currentUser!=null;
    }



}
