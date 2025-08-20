import java.util.Scanner;
                                                       //Sum
 class Main {
    public static void main(String[] args) {
        System.out.println("it works");
        int a = 5;
        int b = 10;
        int sum = a+b;
        System.out.println(sum);

        System.out.println("taking input from the user");
          Scanner sc = new Scanner(System.in);

          System.out.println("enter a number");
          int c = sc.nextInt();
          System.out.println("enter another number");
          int d = sc.nextInt();
          int sum2 = c+d;
          System.out.println("the sum of these numbers is ");
          System.out.println(sum2);
          
        System.out.println("taking input from the user");
        Scanner sc1= new Scanner(System.in);
      //  boolean b1 = sc1.hasNextInt();
     //   System.out.println(b1);
      //  String str = sc1.next();
        String str = sc1.nextLine();
        System.out.println(str);
    }
}