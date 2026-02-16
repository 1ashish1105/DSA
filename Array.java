import java.util.Arrays;
import java.util.Scanner;

public class Array {

    public static void main(String[] args) {
        int []arr = new int[5];
        int []nums = {1,2,3,4,5};
        System.out.println(Arrays.toString(arr));
        System.out.println(nums);
        System.out.println("The two dimension array is ");
        //int [][]ar = new int [5][5];
        int [][]arra ={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        System.out.println(Arrays.deepToString(arra)); 
        Scanner sc = new Scanner(System.in);
        
    }
} 