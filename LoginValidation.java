package testingwork;
import java.util.Scanner;

public class LoginValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

    
        System.out.print("Enter username code (A/S/G): ");
        char usernameCode = sc.next().charAt(0);

        System.out.print("Enter password (integer): ");
        int password = sc.nextInt();

        System.out.print("Enter role ID (1-Admin, 2-Student, 3-Guest): ");
        int roleId = sc.nextInt();

       
        if (roleId == 1 && usernameCode == 'A' && password == 1234) {
            System.out.println("Welcome Admin. Full access granted.");
        }
        else if (roleId == 2 && usernameCode == 'S' && password == 1111) {
            System.out.println("Welcome Student. Limited access granted.");
        }
        else if (roleId == 3) {
            System.out.println("Welcome Guest. View-only access.");
        }
        else {
            System.out.println("Invalid credentials or role.");
        }

        sc.close();
    }
}
