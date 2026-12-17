public class Exercise_5 {
    public static void main(String[] args) {

        int num = 12;
        int n = 2;

        int bitStatus = (num >> n & 1);
        System.out.println("The " + n +  " bit is set to " + bitStatus);
    }
}
