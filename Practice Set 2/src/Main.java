import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

                                               //practice set
      float a = 7/4.0f * 9/2.0f;
        System.out.println(a);

      char grade = 'B';
      grade = (char)(grade + 8);
        System.out.println(grade);

        grade = (char)(grade - 8);
        System.out.println(grade);

        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        System.out.println(A>8);

        int v = 2;
        int u = 3;
        int b = 5;
        int s = 6;
        int sum = (v*v)-(u*u)/(2*b*s);
        System.out.println(sum);

        System.out.println(7*49/7+35/7);
    }
}