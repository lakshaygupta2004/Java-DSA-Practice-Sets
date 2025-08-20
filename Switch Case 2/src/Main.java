import java.util.Scanner;
                                                  //Exercise on Switch Case
public class Main {
    public static void main(String[] args) {
        int s1,s2,s3;
        Scanner sc = new Scanner(System.in);
        System.out.println("your marks of subject 1 = ");
        s1 = sc.nextInt();
        System.out.println("your marks of subject 2 = ");
        s2 = sc.nextInt();
        System.out.println("your marks of subject 3 = ");
        s3 = sc.nextInt();
        float avg = (s1+s2+s3)/3.0f;
        System.out.println("your percentage is = " + avg);

        if(avg >= 40 && s1 >= 33 && s2 >= 33 && s3 >= 33) {
            System.out.println("you are passed ");
        } else {
            System.out.println("you are failed");
        }
        int day = sc.nextInt();
        switch (day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
        }

}}