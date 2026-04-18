import java.util.*;
public class Authorization {
    private  List<User> users = new ArrayList<>();
    public Authorization(){
        users.add(new User("admin", "admin_log", Role.ADMIN));
        users.add(new User("client", "client_log", Role.CLIENT));
    }
    public User login(String name, String password){
        for(User user : users){
            if(user.getUsername().equals(name) && user.getPassword().equals(password)){
                return user;
            }
        }
        return null;
    }
}
