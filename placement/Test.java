

import java.util.Scanner;
public class Test {
public static void main(String[] args){
        // int []arr=new int[] {1,2,3,4,5,6,7,8,};
        // System.out.println(arr[3]);
    //    / arr[1]=12;
        // arr[2]++;
        // System.out.println(Arrays.toString(arr));

       




        int[] arr= new int[]{10,2,5,0,2,7,14,7,11,3};
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
                System.out.println(max);

            }
        }
        
    }
    
}
    