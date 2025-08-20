class thread0 implements Runnable{
    public void run(){
        System.out.println("Hello!");
    }
}
class thread1 extends Thread{
    public void run(){
        while(true){
            System.out.println("Good Morning");
        }
    }
}
class thread2 extends Thread{
    public void run(){
        while(true){
            System.out.println("Welcome");
        }
    }
}
public class Main {                                           //Threads
    public static void main(String[] args) {
         thread1 t1 = new thread1();
         t1.setPriority(10);
         thread2 t2 = new thread2();
         t2.setPriority(5);
        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(t2.getState());
     //    t1.start();
    //     t2.start();
        thread0 t0 = new thread0();
        Thread run1 = new Thread(t0);
        run1.start();
    }
}