class Base {
    protected int i;
}

class Child extends Base {
    private int j;

    public Child(int x, int y) {
        super.i = x;
        j = y;
    }

    public void show() {
        System.out.println("Base i is:" + i);
        System.out.println("Child j is:"+j);
    }
}

public class VariableOverriding {
    public static void main(String[] args) {
        Child ob = new Child(15, 70);
        ob.show();
    }
}
