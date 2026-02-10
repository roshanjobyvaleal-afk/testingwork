package testingwork;
public class Login {

    public static void main(String[] args) {

        String username = "admin";
        String password = "java123";

        if (username.equals("admin") && password.equals("java123")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Access Denied");
        }
    }
}
