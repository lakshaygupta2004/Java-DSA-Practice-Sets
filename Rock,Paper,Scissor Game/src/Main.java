import java.util.Random;
import java.util.Scanner;
                                                      //Rock,Paper,Scissor Game
public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to the game rock,paper,scissors");
        for (int i=1; i<=5; i++) {
            System.out.print(i);
            System.out.println("th Round");

            System.out.println("Enter 1 for rock \n" + "Enter 2 for paper \n" + "Enter 3 for scissor");
            Scanner sc = new Scanner(System.in);
            int userinput = sc.nextInt();
            Random var = new Random();
            int computerinput = var.nextInt(1, 3);
            switch (userinput) {
                case 1 -> System.out.println("You choose rock");
                case 2 -> System.out.println("You choose paper");
                case 3 -> System.out.println("You choose scissor");
                default -> System.out.println("please select valid input");
            }
            if (userinput <= 3) {
                switch (computerinput) {
                    case 1 -> System.out.println("computer choose rock");
                    case 2 -> System.out.println("computer choose paper");
                    case 3 -> System.out.println("computer choose scissor");
                    default -> System.out.println("please select valid input");
                }
            }
            if (userinput == 1 && computerinput == 2) {
                System.out.println("computer won");
            } else if (userinput == 2 && computerinput == 3) {
                System.out.println("computer won");
            } else if (userinput == 3 && computerinput == 1) {
                System.out.println("computer won");
            } else if (userinput > 3 || computerinput > 3) {
                System.out.println("");
            } else if (userinput == 1 && computerinput == 1){
                System.out.println("Draw");
            }else if (userinput == 2 && computerinput == 2){
                System.out.println("Draw");
            }else if (userinput == 3 && computerinput == 3){
                System.out.println("Draw");
            }
             else {
                System.out.println("Congrats! you won the match");
            }
        }
    }
}