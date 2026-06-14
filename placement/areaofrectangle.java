import java.util.Scanner;

public class areaofrectangle{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      System.out.print("Enter first number: ");
        int length= sc.nextInt();
        System.out.print("Enter second number: ");
        int breadth= sc.nextInt();
        int area = length * breadth;
        System.out.println("The area is: " + area);
    }
}