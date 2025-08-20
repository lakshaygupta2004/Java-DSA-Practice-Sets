import java.util.Scanner;

public class Main {                            //Finding Total Marks and Percentage
    public static void main(String[] args) {
        float total = 500;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks of five subjects");
        System.out.println("subject1 = ");
        float a = sc.nextFloat();
        System.out.println("subject2 = ");
        float b = sc.nextFloat();
        System.out.println("subject3 = ");
        float c = sc.nextFloat();
        System.out.println("subject4 = ");
        float d = sc.nextFloat();
        System.out.println("subject5 = ");
        float e = sc.nextFloat();
        float sum = a+b+c+d+e;
        System.out.println("your total marks is = ");
        System.out.println(sum);
        float percentage = (sum/total)*100;
        System.out.println("your percentage is = ");
        System.out.println(percentage);
    }
}