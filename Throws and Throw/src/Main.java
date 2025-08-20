import java.util.InputMismatchException;
import java.util.Scanner;
                                                                         //Throws and Throw
class InvalidInputException extends InputMismatchException{
    public String toString(){
        return "Not a valid Operation";
    }
    public String getMessage(){
        return " Enter a valid Operation";
    }
}
class ZeroException extends ArithmeticException{
    public String toString(){
        return "Cannot divide by 0";
    }
    public String getMessage(){
        return "Enter a number other than 0";
    }
}
class MaxInputException extends InputMismatchException{
    public String toString(){
        return "Number can't exceed 100000";
    }
    public String getMessage(){
        return "Enter a number >= to 100000";
    }
}
class MaxMultipilerReachedException extends ArithmeticException{
    public String toString(){
        return "Cannot multiply by a number < to 7000";
    }
    public String getMessage(){
        return "Enter a number >= to 7000";
    }
}

public class Main {
    public static void main(String[] args) {
       int a,b;
       char op;
       long s;
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers : ");
        a=sc.nextInt();
        b=sc.nextInt();

        if(a>100000 || b>100000) {
            throw new MaxInputException();
        }
            System.out.println("Enter the operation sign : ");
             op = sc.next().charAt(0);

             switch (op){
                 case'+':
                     s=a+b;
                     break;

                 case'-':
                     s=a-b;
                     break;

                 case'/':
                     if(b==0){
                         throw new ZeroException();
                     }
                     else{
                         s=a/b;
                         break;
                     }
                 case'*':
                     if(a>7000 || b>7000){
                         throw new MaxMultipilerReachedException();
                     }
                     else{
                         s=a*b;
                         break;
                     }
                 default:
                     throw new InvalidInputException();
        }
        System.out.println("The answer is : " +s);
    }
}