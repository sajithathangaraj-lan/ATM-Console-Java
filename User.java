import java.util.Scanner;
class User extends Admin {
    private int balance;
    private int pin;
    public int transaction=0,limit=40000;
    public User(int pin,int balance){
        this.pin=pin;
        this.balance=balance;
    }
    public void setPin(int pin){
        this.pin=pin;
    }
    public boolean inLimits(int cash){
        return transaction+cash<=limit;
    }
    public void changePin(int pin){
        if(checkPin( pin)){
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter new pin :");
                int pin1=sc.nextInt();
                System.out.println("Confirm new pin : ");
                int pin2=sc.nextInt();
                if(pin2==pin1){
                    this.pin=pin1;
                    System.out.println("Pin changed to **** successfully");
                }
                else
                    System.out.println("Pin mismatch");
            
        }
        else
            System.out.println("Invalid Pin");
    }
    public int getBalance(){
        return balance;
    }
    public boolean checkPin(int pin){
        return this.pin==pin;
    }
    public void checkBalance(int pin){
        if(checkPin(pin)){
            System.out.println(getBalance());
        }
        else
            System.out.println("Invalid Pin");
    }
    public void deposit(int credit){
        if(isValid(credit)){
        balance+=credit;
        setDepositInATM(credit,'c');
        setTotTransact(credit);
        System.out.println("Amount credited Successfully");
        }
        else{
            System.out.println("Invalid cash entry, Deposit in multiples of 100,200,500");
        }
    }
    public void withdraw(int pin,int debit){
        if(isValid(debit)){
        if(debit>balance)
            System.out.println("Insufficient balance");
        else{
        if(checkPin(pin)){
            balance-=debit;
        if(inLimits(debit)){
        setDepositInATM(debit, 'd');
        setTotTransact(debit);
        System.out.println("Amount withdrawn Successfully...");
        }
        else
            System.out.println("Exceeds transaction limit");
        }
        else
            System.out.println("Invalid Pin");
    }
    }
    else
        System.out.println("Invalid Cash entry, enter multiples of 100,200,500");
    }
}