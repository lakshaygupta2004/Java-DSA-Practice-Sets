public class Main {                                //Recursion and Fibonacci
  //  static void multiplication(int n){
        //  for (int i=1;i<=10;i++){
      //      System.out.format("%d X %d =%d\n", n, i, n*i);
    //    }
  //  }

  //  static int sumRec(int n){
   //     if(n==1){
   //         return 1;
   //     }
   //     return n + sumRec(n-1);
  //  }


    static int fib(int n){
        if(n==1 || n==2){
            return n-1;
        }
        else{
            return fib(n-1) + fib(n-2);
        }
    }
    public static void main(String[] args) {
    //    multiplication(7);


     //   int c = sumRec(4);
     //   System.out.println(c);


        int result = fib(5);
        System.out.println(result);
    }
}