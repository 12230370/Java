abstract class Car{
    abstract void drive();
}
class Wagnor extends Car{
    void drive(){
     System.out.println("Drive");
    }
}
public class Absrtract {
    public static void main(String args[]){
        Wagnor ob=new Wagnor();
        ob.drive();
    }
}