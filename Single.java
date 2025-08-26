//WAP TO SINGLE INHERITANCE
class child {
    protected String name;
    protected int roll;

    public void get() {
        roll = 90;
        name = "Ram";
    }

    public void show() {
        System.out.println("roll" + roll + "Name" + name);
    }
}

class exam extends child {
    private String edate;
    private float per;

    public void input() {
        super.get();
        edate = "17th march";
        per = 789f;
    }

    public void display() {
        super.show();
        System.out.println("roll" + roll + "name" + name + "per" + per);
    }
}

public class Single {
    public static void main(String[] args) {
        exam ob = new exam();
        ob.input();
        ob.display();
    }
}
