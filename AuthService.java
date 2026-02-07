import java.io.*;
import java.util.Scanner;

public class AuthService {

    private static final String FILE_NAME = "users.txt";

    public static void register(String username, String password) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
        writer.write(username + "," + password);
        writer.newLine();
        writer.close();
    }

    public static boolean login(String username, String password) throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return false;

        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            String[] data = scanner.nextLine().split(",");
            if (data[0].equals(username) && data[1].equals(password)) {
                scanner.close();
                return true;
            }
        }
        scanner.close();
        return false;
    }
}
