package Shape;
                                                         //Exercise on Class and Object
class Square{
    int side;

    public int getSide() {
        return side;
    }
    public void setSide(int side) {
        this.side = side;
    }
    public int Area(){
        return this.side*this.side;
    }
}
class Rectangle{
    int length,breadth;

    public int getBreadth() {
        return breadth;
    }
    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }

    public int getLength() {
        return length;
    }
    public void setLength(int length) {
        this.length = length;
    }
    public int Area(){
        return this.length*this.breadth;
    }
}
class Circle{
    double radius;

    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double Area(){
        return Math.PI*(this.radius*this.radius);
    }
}
class Cylinder{
    double radius,height;

    public double getHeight() {
        return height;
    }
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double volume(){
        return Math.PI*(this.radius*this.radius)*this.height;
    }
}
class Sphere{
    double radius;

    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double Area(){
        return 4*Math.PI*(this.radius*this.radius);
    }
}
public class Main {
    public static void main(String[] args) {

       Square s = new Square();
       s.setSide(4);
        System.out.println("Side of Square : " + s.getSide());
        System.out.println("Area of Square : " + s.Area());

      Rectangle r = new Rectangle();
      r.setLength(5);
      r.setBreadth(6);
        System.out.println();
        System.out.println("Length of Rectangle : " + r.getLength());
        System.out.println("Breadth of Rectangle : " + r.getBreadth());
        System.out.println("Area of Rectangle : " + r.Area());

        Circle c = new Circle();
        c.setRadius(5.67);
        System.out.println();
        System.out.println("Radius of Circle : " + c.getRadius());
        System.out.println("Area of Circle : " + c.Area());

        Cylinder cy = new Cylinder();
        cy.setRadius(2.34);
        cy.setHeight(7.85);
        System.out.println();
        System.out.println("Radius of Cylinder : " + cy.getRadius());
        System.out.println("Height of Cylinder : " + cy.getHeight());
        System.out.println("Volume of Cylinder : " + cy.volume());

        Sphere sp = new Sphere();
        sp.setRadius(2.41);
        System.out.println();
        System.out.println("Radius of Sphere : " + sp.getRadius());
        System.out.println("Area of Sphere : " + sp.Area());
    }
}