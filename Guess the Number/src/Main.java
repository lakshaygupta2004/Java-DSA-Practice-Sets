import java.util.Random;
import java.util.Scanner;
                                                  //Guess the Number
class game{
    public int a,b,c=0;

    public int game(){
        Random random = new Random();
        a = random.nextInt(0,100);
        return a;
    }
    public void getuserInput(){
        do{
            Scanner sc = new Scanner(System.in);
            System.out.println("Guess the Number : ");
            b= sc.nextInt();

            if(a>b){
                System.out.println("Think for a bigger number");
            }
            else if(a<b){
                System.out.println("Think for a smaller number");
            }
            c++;
        }while(a!=b);
    }
    public void IsCorrectnumber(){
        System.out.println("Correct Guess");
    }
    public void numberofGuess(){
        System.out.println("Total number of Guesses : " +c);

        if(c<=3){
            System.out.println("Well Done");
        }
        else if(c>3 && c<7){
            System.out.println("Good");
        }
        else{
            System.out.println("Nice try you can do better");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        game player = new game();
        player.game();
        player.getuserInput();
        player.IsCorrectnumber();
        player.numberofGuess();
    }
}