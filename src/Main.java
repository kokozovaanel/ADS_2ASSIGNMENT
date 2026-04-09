import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<BankAccount> accounts = new LinkedList<>();
        MyStack history = new MyStack();
        MyQueue billQueue = new MyQueue();
        MyQueue accountRequests = new MyQueue();

        BankAccount[] fixedAccounts = new BankAccount[3];
        fixedAccounts[0] = new BankAccount(1, "Ali", 150000);
        fixedAccounts[1] = new BankAccount(2, "Sara", 220000);
        fixedAccounts[2] = new BankAccount(3, "John", 100000);

        System.out.println("Fixed Accounts:");
        for (BankAccount acc : fixedAccounts) {
            System.out.println(acc.username + " – " + acc.balance);
        }

        while (true) {
            System.out.println("\nMAIN MENU");
            System.out.println("1 – Enter Bank");
            System.out.println("2 – Enter ATM");
            System.out.println("3 – Admin Area");
            System.out.println("4 – Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.println("\nBANK MENU");
                System.out.println("1. Request Account");
                System.out.println("2. Display Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit");
                System.out.println("5. Withdraw");

                int c = sc.nextInt();
                sc.nextLine();

                if (c == 1) {
                    System.out.print("Username: ");
                    String name = sc.nextLine();

                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();

                    accountRequests.enqueue(new BankAccount(0, name, bal));
                    System.out.println("Request submitted");
                }

                else if (c == 2) {
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts found");
                    } else {
                        int i = 1;
                        for (BankAccount acc : accounts) {
                            System.out.println(i + ". " + acc.username +
                                    " – Balance: " + acc.balance);
                            i++;
                        }
                    }
                }

                else if (c == 3) {
                    System.out.print("Enter username: ");
                    String name = sc.nextLine();

                    boolean found = false;

                    for (BankAccount acc : accounts) {
                        if (acc.username.equalsIgnoreCase(name)) {
                            System.out.println("Found:");
                            System.out.println(acc.username +
                                    " – Balance: " + acc.balance);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Account not found");
                    }
                }

                else if (c == 4) {
                    System.out.print("Username: ");
                    String name = sc.nextLine();

                    boolean found = false;

                    for (BankAccount acc : accounts) {
                        if (acc.username.equalsIgnoreCase(name)) {
                            System.out.print("Deposit: ");
                            double amt = sc.nextDouble();

                            acc.deposit(amt);
                            history.push("Deposit " + amt + " to " + name);

                            System.out.println("New balance: " + acc.balance);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Account not found");
                    }
                }

                else if (c == 5) {
                    System.out.print("Username: ");
                    String name = sc.nextLine();

                    boolean found = false;

                    for (BankAccount acc : accounts) {
                        if (acc.username.equalsIgnoreCase(name)) {
                            System.out.print("Withdraw: ");
                            double amt = sc.nextDouble();

                            if (acc.withdraw(amt)) {
                                history.push("Withdraw " + amt + " from " + name);
                                System.out.println("New balance: " + acc.balance);
                            } else {
                                System.out.println("Insufficient funds");
                            }
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Account not found");
                    }
                }
            }

            else if (choice == 2) {

                System.out.println("\nATM MENU");
                System.out.println("1. Balance enquiry");
                System.out.println("2. Withdraw");

                int c = sc.nextInt();
                sc.nextLine();

                System.out.print("Username: ");
                String name = sc.nextLine();

                boolean found = false;

                for (BankAccount acc : accounts) {
                    if (acc.username.equalsIgnoreCase(name)) {

                        if (c == 1) {
                            System.out.println("Balance: " + acc.balance);
                        } else if (c == 2) {
                            System.out.print("Withdraw: ");
                            double amt = sc.nextDouble();

                            if (acc.withdraw(amt)) {
                                history.push("ATM Withdraw " + amt + " from " + name);
                                System.out.println("New balance: " + acc.balance);
                            } else {
                                System.out.println("Insufficient funds");
                            }
                        }
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Account not found");
                }
            }

            else if (choice == 3) {

                System.out.println("\nADMIN MENU");
                System.out.println("1. Process Account Requests");
                System.out.println("2. Add Bill");
                System.out.println("3. Process Bill");
                System.out.println("4. Show Bill Queue");
                System.out.println("5. Last Transaction");
                System.out.println("6. Undo Transaction");

                int c = sc.nextInt();
                sc.nextLine();

                if (c == 1) {
                    if (accountRequests.empty()) {
                        System.out.println("No requests");
                    } else {
                        BankAccount acc = (BankAccount) accountRequests.dequeue();
                        accounts.add(acc);
                        System.out.println("Account created: " + acc.username);
                    }
                }

                else if (c == 2) {
                    System.out.print("Bill name: ");
                    String bill = sc.nextLine();
                    billQueue.enqueue(bill);
                    System.out.println("Added: " + bill);
                }

                else if (c == 3) {
                    if (billQueue.empty()) {
                        System.out.println("No bills");
                    } else {
                        System.out.println("Processing: " + billQueue.dequeue());
                    }
                }

                else if (c == 4) {
                    billQueue.display();
                }

                else if (c == 5) {
                    if (history.empty()) {
                        System.out.println("No transactions");
                    } else {
                        System.out.println("Last: " + history.peek());
                    }
                }

                else if (c == 6) {
                    if (history.empty()) {
                        System.out.println("Nothing to undo");
                    } else {
                        System.out.println("Undo: " + history.pop());
                    }
                }
            }

            else if (choice == 4) {
                break;
            }
        }

        sc.close();
    }
}