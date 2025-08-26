//WAP to constructor overloading

class Dept {
    private String nm, add, yoe;

    public Dept(){
        nm="Revensao Univerity";
        yoe="2003";
        add="Cuttack";
    }
    public Dept(String a,String b,String c){
      nm=a;
      yoe=b;
      add=c;
    }
    public Dept(Dept ob){
        nm=ob.nm;
        yoe=ob.yoe;
        add=ob.add;
    }
    public void show(){
        System.out.println(nm+""+yoe+""+add);
    }
}

public class ConstructorOverloading {
     public static void main(String[] args) {
        Dept ob=new Dept();
        ob.show();
        Dept sc=new Dept();
        sc.show();
        Dept lk=new Dept();
        lk.show();
     }
}
