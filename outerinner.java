class outerinner {
   int age=90;
   void show(){
    System.out.println("Age"+age);
   } 
   class inner{
     void see(){
        System.out.println("Inner Class");
     }
   }
   public static void main(String[] args) {
     outerinner ob=new outerinner();
     outerinner.inner sc=ob.new inner();
     ob.show();
     sc.see();
   }
}
