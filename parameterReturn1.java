public class parameterReturn1 {
    public static String callhim(String name) {
        return name;
    }

    public static int get(int a, int b) {
        return a + b + 100;
    }

    public static void main(String[] args) {
        String result = callhim("ram");
        System.out.println(result);

        int result1 = get(4, 4);
        System.out.println(result1);
    }
}
