package demo1;

public class Cat extends Animal{
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(this.name+"mao");
    }

    public void bark(){
        System.out.println(super.name+"mimi");
    }
}
