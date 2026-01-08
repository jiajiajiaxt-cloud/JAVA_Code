import java.util.Arrays;

public class test {
    public static void tran(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        while( i < j ){

        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        tran(arr);
    }
    public static void transformer(int[] arr) {
        for ( int i = 0; i < arr.length; i++){
            arr[i] = arr[i] * 2;
        }
    }

    public static void main1(String[] args) {
        int[] arr = {1,2,3};
        transformer(arr);
        System.out.println(Arrays.toString(arr));
    }
}
