import java.util.*;

public class Atm_project {
    public static void main(String[] args) {
        int pin = 1234;
        int balance = 10000;

        int addAmount = 0;
        int withdrawalAmount = 0;

        String name;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your pin number:");
        int password = scanner.nextInt();

        if (password == pin) {
            System.out.println("Enter you name");
            name = scanner.next();
            System.out.println("Welcome " + name);

            while (true) {
                System.out.println("Press 1 to check your balance");
                System.out.println("Press 2 to Add amount");
                System.out.println("Press 3 to withdrawal a amount");
                System.out.println("Press 4 to get a receipt");
                System.out.println("Press 5 to EXIT");

                int opt = scanner.nextInt();
                switch (opt) {
                    case 1:
                        System.out.println("Your current balance is " + balance);
                        break;

                    case 2:
                        System.out.println("How much amount did you want to add to your account:");
                        addAmount = scanner.nextInt();
                        System.out.println("Successfully Credited");
                        balance = addAmount + balance;
                        break;

                    case 3:
                        System.out.println("How much amount did you want to withdrawal: ");
                        withdrawalAmount = scanner.nextInt();
                        if (withdrawalAmount > balance) {
                            System.out.println("You balance is insufficient");
                            System.out.println("Try less than your available balance");
                        } else {
                            System.out.println("Successfully Withdrawal");
                            balance = balance - withdrawalAmount;
                        }
                        break;
                    case 4:
                        System.out.println("Welcome to All in One mini Atm");
                        System.out.println("You available balance:" + balance);
                        System.out.println("Amount deposited" + addAmount);
                        System.out.println("Amount withdrawal" + withdrawalAmount);
                        System.out.println("Thanks for using me");
                        break;
                }
                if(opt == 5){
                    System.out.println("Thank you");
                    break;
                }
            }
        }
        else{
            System.out.println("Wrong pin number");
        }
    }
}