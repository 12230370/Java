class num extends Thread{
    public void run(){
       for (int i = 0; i < 10; i++) {
         System.out.println("From num"+i);
       }
    }
}
class digit extends Thread{
    public void run(){
        for (int i = 0; i < 10; i++) {
          System.out.println("From digit"+i);
        }
    }
}

public class Sort {
    public static void main(String args[]){
        num ob=new num();
        digit sc=new digit();
        System.out.println("1st");
        ob.start();
        System.out.println("2st");
        sc.start();
    }
}
