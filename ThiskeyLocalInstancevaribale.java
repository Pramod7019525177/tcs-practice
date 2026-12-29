public class ThiskeyLocalInstancevaribale {
    static class Student {
        int age = 24; // instance variable

        void display() {
            int age = 22; // local variable
            this.age = 22;
            System.out.println(age + this.age); // This keyword is used to refer to the current object
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
}
