import java.util.Scanner;
public class ATMConsole {
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("1:Admin / 0: User(default)");
            int role=sc.nextInt();
            int choice;
            if(role==1){
                Admin admin = new Admin();
                System.out.println("---You are an Admin---");
                System.out.println("------------------------------------------------------------");
                do{
                    System.out.println("Enter ");
                    System.out.println("1:Deposit Cash in ATM");
                    System.out.println("2:Check Total Deposit available");
                    System.out.println("3:Total Transactions made");
                    System.out.println("0:Exit");
                    System.out.println("------------------------------------------------------------");
                    choice=sc.nextInt();
                    switch(choice){
                        case 1 -> {
                            System.out.println("Enter amount to deposit in ATM:");
                            int credit=sc.nextInt();
                            admin.setDepositInATM(credit,'c');
                        }
                        case 2 -> {
                            System.out.print("Total available balance in the ATM : ");
                            System.out.println(admin.getDepositInATM());
                        }
                        case 3 -> {
                            System.out.print("Total transactions made : ");
                            System.out.println(admin.getTotTransact());
                        }
                        case 0 -> System.out.println("Exiting from Admin mode....");
                        default -> System.out.println("Invalid Choice");
                    }
                    System.out.println("------------------------------------------------------------");
                }while(choice!=0);
            }
            else{
                User user = new User(1234, 1000);
                System.out.println("---You are an User---");
                System.out.println("------------------------------------------------------------");
                do{
                    System.out.println("Enter ");
                    System.out.println("1:Pin change");
                    System.out.println("2:Cash Deposit");
                    System.out.println("3:Cash Withdraw");
                    System.out.println("4:Check Balance");
                    System.out.println("0:Exit");
                    System.out.println("------------------------------------------------------------");
                    choice=sc.nextInt();
                    switch(choice){
                        case 1 ->{
                            System.out.println("Pin change :");
                            System.out.println("Enter pin:");
                            int pin =sc.nextInt();
                            user.changePin(pin);
                        }
                        case 2->{
                            System.out.println("Enter the amount to Deposit:");
                            int credit=sc.nextInt();
                            user.deposit(credit);
                        }
                        case 3 ->{
                            System.out.println("Enter the amount to withdraw");
                            int debit =sc.nextInt();
                            System.out.println("Enter the pin");
                            int pin1=sc.nextInt();
                            user.withdraw(pin1,debit);
                        }
                        case 4->{
                            System.out.println("Checking balance...");
                            System.out.println("Enter the pin ");
                            int pin2 =sc.nextInt();
                            user.checkBalance(pin2);
                        }
                        case 0->{
                            System.out.println("Exit...");
                        }
                        default->{
                            System.out.println("Invalid choice");
                        }
                    }
                    System.out.println("------------------------------------------------------------");
                }while(choice!=0);
            }
    }
}