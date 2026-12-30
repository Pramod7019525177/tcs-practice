public class ThiskeyLocalInstancevaribale {
    static class Student {
        int age = 100; // instance variable

        void display(int age) {
            // local variable
            System.out.println(this.age + age); // This keyword is used to refer to the current object
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display(50);
    }
}
