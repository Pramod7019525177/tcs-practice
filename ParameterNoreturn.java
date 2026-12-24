public class ParameterNoreturn {
    public static void Parameter(int a, int b) {
        int sum = a + b;
        System.out.println(sum);
    }

    public static void main(String[] args) {
        Parameter(10, 20);
    }
}
