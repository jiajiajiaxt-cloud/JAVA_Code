import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;
import  java.util.Arrays;
public class Test {

    public static  String mytoString(int[] array){
        String ret = "[";
//        for(int x: array){
//            ret += x + ",";
//        }
        for(int i = 0;i < array.length; i++){
            if(i< array.length-1){
                ret += array[i] + ",";
            }else{
                ret += array[i];
            }
        }
        ret += "]";
        return ret;
    }
    public static void main116(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};
        String arr_my = mytoString(arr);
        System.out.println(arr_my);

    }

    public static void main15(String[] args) {
        int[] arr = {1,2,3,4};
        for(int x : arr){
            System.out.println(x + " ");
        }

        String arr3 = Arrays.toString(arr);
        System.out.println(arr3);
    }
    public static void main14(String[] args) {
        int[] arr0 = {1,2,3,4};
        //动态初始化
        int[] arr = new int[3];//默认是0
        int[] arr2 = new int[]{1,2,3,4,5,6};

        boolean[] bool = new boolean[3];//默认是0
        String[] stringd = new String[3];//默认是0

    }

    public static double add (double a, double b) {
        return a + b;
    }
    public  static int add(int a, int b){
        return a+b;
    }
    public static void main13(String[] args) {//方法重载
        add(10,20);
        add(10.20,11.21);
        //方法重载 1.方法名称一样2.参数列表不一样3.返回值没有要求

    }



    public static void main12(String[] args) {

        int m = add(10,90);
        System.out.println(m);
    }
    public static void main11(String[] args) {
        int n = 7;
        int i = 1;
        for(i = 2; i <= Math.sqrt(n); i++){
            if (n % i== 0){
                System.out.println("yes");
                break;
            }
        }
        if (i > Math.sqrt(n)){
            System.out.println("no");
        }
    }

    public static void main10(String[] args) {
        //随机生成一个数字（Random）import java.util.Random;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int num = random.nextInt(500);

        while(true){
            int a = scanner.nextInt();
            if (a == num){
                System.out.println("right");
                break;
            }else if (a < num){
                System.out.println("small");
            }else{
                System.out.println("big");
            }
        }

    }


    public static void main9(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()){
            int a = scanner.nextInt();
            System.out.println(a);
        }
    }

    public static void main8(String[] args) {

        Scanner scanner= new Scanner(System.in);
        System.out.println("输入name");
        String name = scanner.nextLine();
        System.out.println("name："+ name);
        scanner.nextLine();//处理回车

        System.out.println("输入年龄");
        int age = scanner.nextInt();
        System.out.println("年龄"+ age);
        scanner.nextLine();//处理回车
        System.out.println("输入体重");
        double h = scanner.nextDouble();
        System.out.println("体重"+ h);
        scanner.nextLine();//处理回车


    }
    public static void main7(String[] args) {
        int i = 1;
        while(i < 100){
            if(i % 3 != 0){
                i++;
                continue;
            }else if(i % 5 != 0){
                i++;
                continue;
            }else {
                System.out.println(i);
            }
            i++;
        }
    }
    public static void main6(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int j = 1;
        int sum = 0;
        while(j <= n){
            int i = 1;
            int ret = 1;
            while(i <= j){
                ret *= i;
                i++;
            }
            sum += ret;
            j++;
        }
        System.out.println(sum);
    }

    public static void main5(String[] args) {
        int a = 1;
        while (a < 10){
            a++;
        }
        System.out.println(a);
    }

    public static void main4(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        switch (a){
            case 1:
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            default:
                System.out.println("3");
                break;
        }
    }

    public static void main3(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        int b = 0;
        if(a > 5 && a < 20){
            b = 3;
        }else if(a > 20){
            b = 2;
        }else{
            b = 1;
        }
        System.out.println(b);
    }

    public static void main2(String[] args) {
        int a = 10;
        int b = 0;
        if(a > 200){
            b = 20;
        }else{
            b = 30;
        }
        System.out.println(b);

        if(a > 5 && a < 20){
            b = 3;
        }else if(a > 20){
            b = 2;
        }else{
            b = 1;
        }
        System.out.println(b);
    }
    public static void main1(String[] args) {
        System.out.println("132");
    }
}
