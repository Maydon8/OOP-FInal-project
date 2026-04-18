public class Checker {
    public static boolean emailChecker(String email){
        return email !=null && email.contains("@") && email.contains(".");
    }

    public static boolean nameChecker(String name){
        return name != null && name.matches("[a-zA-Z]{2,}");
    }

    public static boolean phoneChecker(String phone){
        return phone != null && phone.matches("\\d{7,15}");
    }
}
