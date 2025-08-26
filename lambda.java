interface A{
    void show(int n);
}
public class lambda {
   public static void main(String[] args) {
      A ob=(int n)->
       System.out.println("in show");
       ob.show(8);
   }
}