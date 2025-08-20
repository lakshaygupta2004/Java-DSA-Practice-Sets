
                                                  //practice set
class circle{
    public int radius;
    circle(int r){
        this.radius = r;
        System.out.println("It is circle");
    }
    public double area(){
        return Math.PI*this.radius*this.radius;
    }
}
class cylinder extends circle{
    public int height;
    cylinder(int r,int h){
        super(r);
        this.height = h;
        System.out.println("It is cylinder");
    }
    public double volume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
}
public class Main {
    public static void main(String[] args) {
        cylinder obj = new cylinder(12,4);
        circle c = new circle(12);
        obj.area();
        obj.volume();
        c.area();
    }
}