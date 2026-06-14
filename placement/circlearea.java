import java.util.Scanner;
public class circlearea {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double radius=sc.nextDouble();
        double area= 3.14159*radius*radius;
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
    }
}
