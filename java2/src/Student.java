public class Student {
    public String name;
    public double height;
    public double weight;
    public int age;
    public Student(){
        this("jia",12,13);
        System.out.println("nothing");
    }

    public Student(String name, double height, int age) {
        this.name = name;
        this.height = height;
        this.age = age;
    }

    public Student(double height, double weight){
        this.height = height;
        this.weight = weight;
    }

    public void doClass(){
        System.out.println(this.age+"study");
    }

}
