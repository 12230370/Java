public class Anonymous {
    void get(){
        System.out.println("In Get");
    }
    public static void main(String args[]){
        new Anonymous().get(); //anonymous object
        new Anonymous().get();
    }
}