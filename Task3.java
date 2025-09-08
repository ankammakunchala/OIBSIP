import java.util.Scanner;

public class OasisTask3{
    private static String userid;
    private static String password;

    public static void main(String args[]) {
        System.out.println("---------Welcome to Atm-----------");
        Scanner S = new Scanner(System.in);
        boolean w = true;

        while (w) {
            System.out.println("1.Register\n2.Exit");
            System.out.println("Choose your option");
            int a1 = S.nextInt();

            if (a1 == 1) {
                System.out.println("Please enter user id to register: ");
                userid = S.next();
                System.out.println("Please enter password for Registration: ");
                password = S.next();
                System.out.println("Please enter your name: ");
                String name = S.next();
                System.out.println("Please enter your Account Number: ");
                long Accno = S.nextLong();

                System.out.println("Registered Successfully");

                Account a = new Account(name, Accno);
                System.out.println();
                System.out.println("===========================");
                System.out.println("1.Login\n2.Exit");
                int a2 = S.nextInt();
                boolean w1 = true;

                if (a2 == 1) {
                    while (w1) {
                        System.out.println("For Login please enter correct username and password");
                        System.out.println("Please enter user id for Login: ");
                        String userid1 = S.next();
                        System.out.println("Please enter password for Login: ");
                        String password1 = S.next();

                        if (userid.equals(userid1) && password.equals(password1)) {
                            System.out.println("Login Successfully");
                            boolean w3 = true;

                            while (w3) {
                                System.out.println("\n--------Welcome to ATM services--------------");
                                System.out.println("What are you looking for ?");
                                System.out.println("1.Withdraw\n2.Deposit\n3.Transfer\n4.Transaction History\n5.Balance Check\n6.Exit");
                                int a3 = S.nextInt();

                                switch (a3) {
                                    case 1:
                                        System.out.println("Please enter an amount to Withdraw: ");
                                        double withd = S.nextDouble();
                                        a.withdraw(withd);
                                        break;
                                    case 2:
                                        System.out.println("Please enter an amount to Deposit : ");
                                        double depo = S.nextDouble();
                                        a.deposit(depo);
                                        break;
                                    case 3:
                                        System.out.println("Please enter Recipient Account Number: ");
                                        long recNum = S.nextLong();
                                        System.out.println("Please enter an amount to Transfer: ");
                                        double trans = S.nextDouble();
                                        a.transfer(recNum, trans);
                                        break;
                                    case 4:
                                        a.transactionHistory();
                                        break;
                                    case 5:
                                        a.checkBalance();
                                        break;
                                    case 6:
                                        w1 = false;
                                        w = false;
                                        w3 = false;
                                        System.out.println("Exit Successfully. Thank You!");
                                        break;
                                    default:
                                        System.out.println("Invalid case, please enter valid case ");
                                }
                            }
                        } else {
                            System.out.println("User id and password is Incorrect. Try again.");
                        }
                    }
                } else if (a2 == 2) {
                    w1 = false;
                    w = false;
                    System.out.println("Exit Successfully. Thank You!");
                }
            } else if (a1 == 2) {
                w = false;
                System.out.println("Exit Successfully. Thank You!");
            } else {
                System.out.println("Invalid case, please enter valid case ");
            }
        }
        S.close();
    }
}

