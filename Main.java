
    import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

         

            


            if (choice == 1) {
                System.out.print("Username: ");
                String user = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();

                AuthService.register(user, pass);
                System.out.println("Registered successfully!");

            } else if (choice == 2) {
                System.out.print("Username: ");
                String user = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();

                if (AuthService.login(user, pass)) {
                    System.out.println("Login successful!");
                } else {
                    System.out.println("Invalid credentials!");
                }

            } else {
                System.out.println("Goodbye!");
                break;
            }
        }
        sc.close();
    }
}


