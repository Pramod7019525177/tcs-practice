public class class$object {
    static class Student {
        int age = 20;
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.age = 25;
        System.out.println(s1.age);
        System.out.println(s2.age);

    }
}
