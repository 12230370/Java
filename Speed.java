import java.util.Scanner;

class Speed {
   double len, h;

   Speed() {
      len = 0;
      h = 0;
   }

   Speed(double a, double b) {
      len = a;
      h = b;
   }

   void output() {
      double c;
      c = (len * h);
      System.out.println("The area is:" + c);
   }
}

class Demo {
   public static void main(String args[]) {
      Speed ob = new Speed();
      Speed sc = new Speed(45.3, 56.7);
      ob.output();
      sc.output();
   }
}
