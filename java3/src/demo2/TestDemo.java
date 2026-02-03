package demo2;

import demo1.Animal;

class Bird extends Animal{

    public Bird(String name, int age) {
        super(name, age);
    }

    public void test(){
        System.out.println(this.age);
        System.out.println(this.foot);
        System.out.println();
    }
}

public class TestDemo {
    public static void main(String[] args) {
        Bird bird = new Bird("jiujiu",1);

        System.out.println(bird.age);
        System.out.println();
    }
}
