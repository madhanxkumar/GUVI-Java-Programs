import java.io.IOException;
import java.util.Scanner;

public class TakingInput {
    public static void main(String[] args) throws IOException {
        Scanner scanner  = new Scanner(System.in);

        System.out.print("Enter your ID : ");
        int id = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter your name : ");
        // char username = (char) System.in.read();
        String username = scanner.nextLine();

        System.out.print("Enter your age : ");
        byte age = scanner.nextByte();

        scanner.nextLine();

        System.out.print("Enter your City : ");
        // char username = (char) System.in.read();
        String city = scanner.nextLine();

        System.out.print("Enter your Gender (M/F) : ");
        char gender = scanner.next().charAt(0);

        System.out.print("Enter your DOB (DD MM YYYY) : ");
        byte dd = scanner.nextByte();
        byte mm = scanner.nextByte();
        short yy = scanner.nextShort();


        System.out.println("ID is : " + id);
        System.out.println("Welcome : " + username);
        System.out.println("Age is : " + age);
        System.out.println("City is : " + city);
        System.out.println("Gender is : " + gender);
        System.out.println("DOB is : " + dd + "-" + mm + "-" + yy);

        scanner.close();
    }

}
