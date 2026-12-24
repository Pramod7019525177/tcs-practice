public class noParameterReturn {
    public static String greeting() {
        String s = "Ram";
        return s;

    }

    public static int getmultiple() {
        int a = 20;
        int b = 30;
        int multiple = a * b;
        return multiple;
    }

    public static void main(String[] args) {
        String result = greeting();
        System.out.println(result);

        int result1 = getmultiple();
        System.out.println(result1);
    }

}
