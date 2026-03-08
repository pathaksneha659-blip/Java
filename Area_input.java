import java.util.Scanner;
public class Area_input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the radius of circle:");
        double r=sc.nextDouble();
        double area=3.14*r*r;
        System.out.println("The area of given circle is:" + area);
        sc.close();
    }
}
