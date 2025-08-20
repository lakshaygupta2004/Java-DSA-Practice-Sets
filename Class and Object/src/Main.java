class employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void  setName(String n){
        name = n;
    }
}


class cellphone{
    public void ringing(){
        System.out.println("ringing...");
    }
    public void vibrating(){
        System.out.println("vibrating...");
    }
}


class square{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}
public class Main {                                      //Class and Object
    public static void main(String[] args) {


          employee laksh = new employee();
          laksh.setName("Lakshay gupta");
          laksh.salary = 50000;
        System.out.println(laksh.getSalary());
        System.out.println(laksh.getName());


        cellphone tecno = new cellphone();
        tecno.ringing();
        tecno.vibrating();


         square sq = new square();
          sq.side = 5;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());
       }
    }