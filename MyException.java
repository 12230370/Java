class MyException extends Exception {
    MyException(String a) {
        super(a);
    }
    public static void main(String[] args) {
        double a = 23.3444444;
        double b = 0.00;
        try {
            if (b == 0) {
                throw new MyException("Division by zero is not allowed");
            }
            float d = (float) a / (float) b;
            if (d < 0.0) {
                throw new MyException("Result is negative");
            }
        } catch (MyException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            System.out.println("Programme End");
        }
    }
}
