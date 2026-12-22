public class main {
    public static void main(String[] args) {

        int num = 1234;
        int rev = 0;

        while (num > 0) {
            num = num / 10;
            System.out.println(num);
        }
    }
}