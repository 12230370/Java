import java.util.Scanner;

class About {
    public String email;
    public String Account;
    public String name, n;
    public String mob;
    public String address;
    public double Balance;
    public double bal;
    public double w;

    void get() {
        System.out.println("****************Welcome to State Bank Of India********************");
        Scanner v = new Scanner(System.in);
        System.out.println("Enter The Account Number: ");
        Account = v.next();
        System.out.println("Enter The Customer's First Name:");
        name = v.next();
        System.out.println("Enter The Customer's Last Name:");
        n = v.next();
        System.out.println("Enter The Customer Mobile No.:");
        mob = v.next();
        System.out.println("Enter The Address of Customer:");
        address = v.next();
        System.out.println("Enter The e-mail of Customer:");
        email = v.next();
        System.out.println("Enter The Initial Balance:");
        Balance = v.nextDouble();
        v.close();
    }

    void show() {
        System.out.println("---------The details are:-----------");
        System.out.println("The customer name is:" + name + " " + n);
        System.out.println("The mobile number is:" + mob);
        System.out.println("The address is:" + address);
        System.out.println("The Mail Is:" + email);
        System.out.println("The Initial Balance Is:" + Balance);
    }

    void Diposite() {
        System.out.println("Enter your amount");
        Scanner x = new Scanner(System.in);
        bal = x.nextDouble();
        Balance = Balance + bal;
        Display();
        x.close();
    }

    void Withdraw() {
        double amt;
        System.out.println("Enter Your Withdrawn Amount:");
        Scanner sc = new Scanner(System.in);
        amt = sc.nextDouble();
        if (amt > Balance) {
            System.out.println("Insufficient Fund");
        } else {
            Balance = Balance - amt;
            System.out.println("Amount Withdrawn Successfully");
        }
        Display();
        sc.close();
    }

    void Display() {
        System.out.println("The Balance is" + Balance);
    }

    void exit() {
        System.out.println("Thank You For Transaction. See You Again");
    }
}

class Bank {
    public static void main(String args[]) {
        About money = new About();
        money.get();
        money.show();
        int ch;
        do {
            System.out.println("1.Diposite");
            System.out.println("2.Withdraw");
            System.out.println("3.Display");
            System.out.println("4.Exit");
            System.out.println("Enter your choice:");
            Scanner l = new Scanner(System.in);
            ch = l.nextInt();
            l.close();
            switch (ch) {
                case 1:
                    money.Diposite();
                    break;
                case 2:
                    money.Withdraw();
                    break;
                case 3:
                    money.Display();
                    break;
                case 4:
                    money.exit();
                    break;
                default:
                    System.out.println("Enter correct choice:");
                    break;
            }
        } while (ch != 4);
    }
}