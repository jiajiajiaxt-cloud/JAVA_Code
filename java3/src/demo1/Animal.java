package demo1;

public class Animal {
    public String name;
    public int age;
    protected int foot;
    String look;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void eat(){
        System.out.println(this.name+"eat");
    }
}
