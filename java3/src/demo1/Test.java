package demo1;

public class Test {
    public static void test1(Animal animal){

    }

    public static Animal test2(){//返回值传参
        return new Dog("test2animal",2);
    }

    public static void main(String[] args) {
//        Dog dog = new Dog("狗",5);
//        dog.bark();
//        System.out.println(dog);
//        Cat cat = new Cat("mao",6);
//        cat.bark();

//        Animal animal = new Animal("fafa",12);
//        animal = dog;

        Animal animal = new Dog("anidog",12);//直接赋值
        Dog dog = new Dog("狗",5);
        test1(dog);//参数传递

        //

    }
}
