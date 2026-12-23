public class p3 {
    public static int getsum(int a, int b) {
        int sum = a + b;
        return sum;
    }

    public static String geet(String name) {
        String greeting = "hellow " + name;
        return greeting;
    }

    public static double getDouble(double a, double b) {
        double sum = a * b;
        return sum;
    }

    public static void main(String[] args) {
        int result = getsum(4, 3);
        System.out.println(result);

        String result2 = geet("Ramsita");
        System.out.println(result2);

        double result3 = getDouble(2.1, 3000.7);
        System.out.println(result3);
    }
}
