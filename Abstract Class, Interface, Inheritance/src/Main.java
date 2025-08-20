                                                       //Abstract Class,Interface and Inheritance
abstract class Pen{
    abstract void write();
    abstract void refill();
}
  interface NewPen{
    void write2();
}
 interface AnotherPen extends NewPen{
    void write1();
 }
class FountainPen extends Pen implements NewPen,AnotherPen{
    public void write2(){
        System.out.println("Writing in cursive");
    }
    public void write1(){
        System.out.println("Writing in Another Font");
    }
    public void write(){
        System.out.println("Write");
    }
    public void refill(){
        System.out.println("Refill");
    }
    public void ChangeNib(){
        System.out.println("Changing the Nib");
    }
}

public class Main {
    public static void main(String[] args) {
        FountainPen Pen = new FountainPen();
        Pen.write();
        Pen.refill();
        Pen.ChangeNib();
        Pen.write2();
        Pen.write1();
    }
}