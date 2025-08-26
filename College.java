class Student{
    String name;
    String roll;
    Student(){
      System.out.println(name);
      System.out.println(roll);
    }
    Student(String n,String r){
        name=n;
        roll=r;
        System.out.println("Name"+name);
        System.out.println("Roll"+r);
    }
    Student(Student z){
        name=z.name;
        roll=z.roll;
        System.out.println("Name"+name);
        System.out.println("Roll"+roll);
    }
    public static void main(String args[]){
        Student s1=new Student();
        Student s2=new Student("Guru", "03BCA2206");
        Student s3=new Student(s2);
    }
}
