import java.util.Scanner;
                                                            //Switch Case
public class Main {
    public static void main(String[] args) {
     /*   int age = 56;
         if (age>56)
             System.out.println("you are experienced");

         else if(age>46)
             System.out.println("you are semi - experienced");

         else
             System.out.println("you are not experienced"); */

        System.out.println("enter your age");
         int age;
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();

        switch(age){
            case 16:
                System.out.println("you are teenage");
                break;

            case 18:
                System.out.println("you are going to college");
                break;

            case 22:
                System.out.println("you are graduated");
                break;

            case 23:
                System.out.println("you are going to join a job");
                break;

            default:
                System.out.println("enjoy your life");
        }

    }
}