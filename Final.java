class Student{
    private int roll;
    public void Accept(){
        roll=56;
    }
    public void show(){
        System.out.println("Roll:"+roll);
    }
    protected void finalize(){
        System.out.println("Closed");
    }
}

public class Final {
    public static void main(String args[]){
        new Student().Accept();
        new Student().finalize();
        new Student().show();
    }
}
