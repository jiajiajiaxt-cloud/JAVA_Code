import java.util.Arrays;

public class test {

    public static void main5(String[] args) {
         int[][] arr = new int[2][];
         arr[0] = new int[]{12,3,4,5,};
         arr[1] = new int[]{3,4};
         for(int i = 0; i < arr.length; i++){
             for(int j = 0; j < arr[i].length; j++){
                 System.out.print(arr[i][j]+" ");
             }
             System.out.println();
         }

        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.deepToString(arr));
    }
    //二维数组
    public static void main4(String[] args) {
         int[][] arr = {{1,2,3},{1,2,3}};
         int[][] brr = new int[][]{{1,1,1},{2,2,2}};
         int[][] crr = new int[2][3];
         int[][] drr = new int[2][];//可以省略列v并不能省略行（不规则二维数组）
    }
    public static boolean three(int[] arr){
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 != 0){
                count++;
                if(count == 3){
                    return true;
                }
            }else{
                count = 0;
            }
        }
        return false;
    }
    public static int[] sum(int[] arr, int target) {
        int[] ret = new int[]{-1,-1};
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length;j++){
                if(arr[i]+arr[j]==target){
                    ret[0] = i;
                    ret[1] = j;

                }
            }
        }
        return ret;
    }
    public static void main3(String[] args) {
        int[] arr = {2,4,5,67,8,10,9};
        int tar = 90;
        int[] ret = sum(arr,tar);
        System.out.println(Arrays.toString(ret));
    }

    public static void tran(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        while( i < j ){
            while(arr[i]%2!=0 && i < j){
                i++;
            }
            while(arr[j]%2==0 && i < j){
                j--;
            }
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            i++;
            j--;
        }
    }
    public static void main2(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        tran(arr);
        System.out.println(Arrays.toString(arr));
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
