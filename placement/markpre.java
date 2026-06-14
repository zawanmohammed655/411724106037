import java.util.Scanner;
public class markpre {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int marks=sc.nextInt();
        int marks2=sc.nextInt();
        int marks3=sc.nextInt();
        int total=marks+marks2+marks3;
        double percentage=(total/300.0)*100;
        System.out.println("Total marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}
