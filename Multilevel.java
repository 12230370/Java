class GrandFather{
    private String name;
    public GrandFather(String ob){
        name=ob;
    }
    public void show(){
        System.out.println("Name"+name);
    }
}
class Father extends GrandFather{
    private double salary;
    public Father(String a,double d){
        super(a);
        salary=d;
        System.out.println(a);
    }
    public void show(){
        super.show();
        System.out.println("salary"+salary);
    }
}
class son extends Father{
    private String age;
    public son(String x,double d,String z){
        super(x, d);
        age=z;
        System.out.println(x);
        System.out.println(d);
    }
    public void display(){
        super.show();
        System.out.println("son age"+age);
    }
}

public class Multilevel {
    public static void main(String[] args) {
        son sc=new son("Guru", 89000.00, "70 years");
        sc.display();
    }
}
