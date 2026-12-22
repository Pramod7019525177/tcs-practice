public class p4 {
    static class NumberUtility {
        int getNumber() {
            return 10;
        }
    }

    public static void main(String[] args) {
        NumberUtility helper = new NumberUtility();
        int storeAge = helper.getNumber();
        System.out.println(storeAge);
    }
}