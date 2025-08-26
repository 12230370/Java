class name{
    name(){
        System.out.println("In name");
    }
    name(int b){
        System.out.println("In Name int");
    }
}
class person extends name{
    person()
    {
        System.out.println("In person");
    }
    person(int n){
        super(n);
        System.out.println("In persion int");
    }
}
public class Super {
    public static void main(String args[]){
        person p=new person(6);
    }
}
