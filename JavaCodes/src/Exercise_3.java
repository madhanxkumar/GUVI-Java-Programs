import java.util.Scanner;

public class Exercise_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // calculator based on user input

        System.out.print("Enter the First Number : ");
        int num_1 = sc.nextInt();

        System.out.print("Enter the Second Number : ");
        int num_2 = sc.nextInt();

        int sum = num_1 + num_2;
        System.out.println("Sum is " + sum);

        int sub = num_1 - num_2;
        System.out.println("Sub is " + sub);

        int mul = num_1 * num_2;
        System.out.println("Mul is " + mul);




    }
}
