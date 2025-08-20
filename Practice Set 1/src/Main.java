import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

                                                            // Practice set
        int a = 10;
        int b = 20;
        int c = 30;
        int sum = a+b+c;
        System.out.println("sum of three numbers is : ");
        System.out.println(sum);

        float sub1 = 60;
        float sub2 = 87;
        float sub3 = 76;
        float cgpa = (sub1+sub2+sub3)/30;
        System.out.println(cgpa);

        System.out.println("What is your name");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("Hello " + name + " have a good day");

        System.out.println("What is your number");
        Scanner sc1 = new Scanner(System.in);
        System.out.println(sc1.hasNextInt());

        double kilometer = 25;
        double miles = (kilometer/1.609);
        System.out.println(miles);
    }
}