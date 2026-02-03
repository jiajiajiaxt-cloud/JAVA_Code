public class TestDemo {
    public static void main(String[] args) {
        Student stu1 = new Student(180,80);
        stu1.height = 180;
        stu1.doClass();
    }
    public static void main2(String[] args) {
        Student stu1 = new Student();
        stu1.height = 180;
        stu1.doClass();
    }
    public static void main1(String[] args) {
        Dog s1 = new Dog();
        s1.age = 8;
        s1.name = "jiajia";
        s1.show();
        Dog s2 = new Dog();
        s2.age = 2;
        s2.name = "xx";
        s2.show();

    }
}
