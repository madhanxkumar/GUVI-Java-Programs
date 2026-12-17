public class Variables {

    int userAge = 12;
    static int pageCounter = 0;

    void add() {
        int x = 12;
        int y = x + userAge;
    }
    void sub() {
        int x = 20;
        int y = 34;
        int z = x + y;

    }
    public static void main(String[] args) {
        int age = 34;
        System.out.println(pageCounter);

        //Integer type
        byte smallNumber = 127;
        short shortNumber = 32000;
        int intNumber = 453456234;
        long longNumber = 676867866767L;

        // floating type
        float floatNumber = 2.14f;
        final double PI = 3.145645;

        // character type
        char letter = 'a';
        char letter_2 = 97;

        // boolean type
        boolean flag = true;

        // type casting
        int num = 12;
        double num_2 = num;

        double x_num = 45.55;
        int x_num_2 = (int) x_num;

        byte age_b = (byte) age;

        // type casting b/w char and int
//        char letter_var = 'A';
//        System.out.println("Int Letter :" + letter_var);

        char letter_var = 65;
        System.out.println("Char Letter :" + letter_var);

        double d = 35.44;
        Double d1 = d;

        String str = "1234";
        int num_str = Integer.parseInt(str);

        double d4 = Double.valueOf("566.55");

    }
}
