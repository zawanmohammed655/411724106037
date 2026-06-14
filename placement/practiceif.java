// import java.util.Scanner;
public class practiceif{
    public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Enter a number:");
    //     int num = sc.nextInt();
    //     if(num>=90&&num<=100){
    //         System.out.println("Grade A");
    //     }
    //     else if(num>=80&&num<90){
    //         System.out.println("Grade B");
    //     }
        // else if(num>=70&&num<80){
        //     System.out.println("Grade C");
        // }
        // else if(num>=60&&num<70){
        //     System.out.println("Grade D");
        // }
        // else if(num>=50&&num<60){
        //     System.out.println("Grade F");
        // }
            // else{
            //     System.out.println("fail");
        
            // }
 
    
        // Scanner sc=new Scanner(System.in);
        // System.out.print("Enter total unit of current:");
        // int unit=sc.nextInt();
        // int bill=0;
        // if (unit<= 100) {
        //     bill = unit* 5;
        // } else if (unit <= 200) {
        //     bill = (100 * 5)+ (unit - 100) * 6;
        // } else if (unit<=300){
        //     bill = (100 * 5)+(100 *6) + (unit - 200) * 7;
        // } else{
        //     bill=(100*5)+(100*6)+(100*7)+(unit-300)*8;
        // }
        // System.out.println("Total Bill="+bill);
        // int[] array=new int[] {10,20,30,40,50};
        // int target=30;
        // for(int i=0;i<array.length;i++){
        //     if(array[i]==target){
        //         System.out.println(true);
        // //         break;
        //     }

        // }
            int[] array=new int[] {10,20,30,40,50};
            int sum=0;
            for(int i=0;i<array.length;i++){
                sum+=array[i];
            }   System.out.println("Sum of array elements:"+sum/array.length);

    }
}


       
    
