public class Operators {
    public static void main(String[] args) {

        // arithmetic operators

        int a = 12;
        int b = 5;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // relational operators (compare values)
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a > b : " + (a > b));
        System.out.println("a <= b : " + (a <= b));
        System.out.println("a >= b : " + (a >= b));

        // assignment operators

        int x = 12;
        x += 5;
        x -= 1;
        x *= 4;
        x %= 2;
        x /= 2;

        // unary operator
        x = 10;
        System.out.println("X is : " + x);
        System.out.println("X++ is : " + x++);
        System.out.println("X is : " + x);

        System.out.println("++X is : " + ++x);
        System.out.println("X is : " + x);

        System.out.println("X-- is : " + x--);
        System.out.println("X is : " + x);

        System.out.println("--X is : " + --x);
        System.out.println("X is : " + x);


        // logical operators
        int c = 15;
        System.out.println("a > b and a > c : " + (a > b && a > c));
        System.out.println("a > b or a > c : " + (a > b || a > c));
        System.out.println("!a == b : " + !(a == b));

        // bitwise operator
        int d = 0b1010;
        int e = 0b1100;

        System.out.println("d & e :" + (d & e));
        System.out.println("d | e :" + (d | e));
        System.out.println("d ^ e :" + (d ^ e));
        System.out.println("~d :" + (~d));

        // shift operators




    }
}
