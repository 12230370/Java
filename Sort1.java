class numeric implements Runnable{

    @Override
    public void run() {
       for (int i = 0; i < 10; i++) {
          System.out.println("From numeric"+i);
       }
    }
}
class digits implements Runnable{

    @Override
    public void run() {
       for (int i = 0; i < 10; i++) {
          System.out.println("From digits"+i);
       }
    }
}
public class Sort1 {
    public static void main(String[] args) {
        numeric ob=new numeric();
        digits sc=new digits();
        Thread x=new Thread(ob);
        Thread y=new Thread(sc);
        x.start();
        y.start();
    }
}
