class Runna {
    public static void main(String[] args) {
        Runnable ob=()->{
            for(int i=0;i<100;i++){
                System.out.println(i);
            }
        };
        Thread t1=new Thread();
        t1.start();
       
    }
}
