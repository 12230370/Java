class Overloading {
    private static void display(int a) {
        System.out.println("Number: " + a);
    }

    private static void display(int a, int b) {
        System.out.println("Number: " + a + " and " + b);
    }

    public static void main(String[] args) {
        display(1);
        display(1, 4);
    }
}
