import java.util.*;

public class ATM {
    int PIN = 1234;
    int Balance;
    Scanner sc = new Scanner(System.in);

    public void checkPin()
    {
        System.out.println("Please enter your PIN:");
        System.out.println();
        int enteredpin = sc.nextInt();
        System.out.println();

        if (enteredpin == PIN) {

            menu();
        } else {
            System.out.println("Please enter a valid PIN");
            System.out.println();
        }
    }

    public void menu()
    {
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.println();
        int queryno = sc.nextInt();
        System.out.println();

        switch (queryno) {
            case 1:
                checkBalance();
                break;

            case 2:
                depositMoney();
                break;

            case 3:
                withdrawMoney();
                break;

            case 4:
                exit();
                break;

            default:
                System.out.println("Please enter a valid option");
                System.out.println();

        }
    }

    public void checkBalance()
    {
        System.out.println("Balance: " + Balance);
        System.out.println();
        menu();
    }

    public void depositMoney()
    {
        System.out.println("Enter the amount you want to deposit:");
        System.out.println();

        int deposited = sc.nextInt();
        System.out.println();

        System.out.println("You have deposited: " + deposited + " Rupees");
        System.out.println();

        Balance += deposited;

        System.out.println("Deposit Successful");
        System.out.println();

        menu();
    }

    public void withdrawMoney()
    {
        System.out.println("Enter the amount you want to withdraw:");
        int drawn = sc.nextInt();
        System.out.println();

        if (Balance >= drawn) {
            System.out.println("You have withdrawn: " + drawn + " Rupees");
            System.out.println();
            Balance -= drawn;
        } else {
            System.out.println("Insufficient Balance");
            System.out.println();
        }

        menu();
    }

    public void exit()
    {
        System.out.println("Thank you for choosing our services!");
        System.out.println();
        System.out.println("Have a great day!");            
        System.out.println();
        System.out.println("Visit again!");
        System.out.println();

    }

    public static void main(String[] args) {
        System.out.println("Welcome!!");
        System.out.println();
        ATM ob = new ATM();
        ob.checkPin();
    }
}
