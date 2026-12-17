import java.util.Scanner;

public class Exercise_4 {
    public static void main(String[] args) {

        // convert days into years, weeks and days
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.of.days : ");
        int days = sc.nextInt();

        int years = (days / 365);
        int weeks = (days % 365) / 7;
        days = days - ((years * 365) + (weeks * 7));

        System.out.println("Years : " + years);
        System.out.println("Weeks : " + weeks);
        System.out.println("Days : " + days);

    }
}
