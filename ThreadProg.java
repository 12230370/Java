class Ram implements Runnable{
      public void run(){
       for (int i = 0; i < 100; i++) {
           System.out.println("Hi");
       }
         System.out.println("End");
    }
}
class Rabi implements Runnable{
    public void run(){
        for (int i = 0; i < 100; i++) {
            System.out.println("HELLO");
        }
        System.out.println("End");
     }
}

public class ThreadProg {
    public static void main(String[] args) {
        Ram  ob=new Ram();
        Rabi sc=new Rabi();
        Thread t=new Thread(ob);
        Thread p=new Thread(sc);
        t.start();
        p.start();
    }
}
