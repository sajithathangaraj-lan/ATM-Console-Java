class Admin{
    private int depositInATM;
    private  int totTransact;
    public boolean isValid(int cash){
        return cash%100==0;
    }
    public  void setDepositInATM(int depositInATM,char process){
        if(isValid(depositInATM)){
        if(process=='c'){
            this.depositInATM+=depositInATM;
            System.out.println("Deposited in the ATM successfully...");
        }
        if(process=='d')
            this.depositInATM-=depositInATM;
    }
    else
        System.out.println("Invalid entry,Enter in multiples of 100,200,500");
    }
    public void setTotTransact(int perDay){
        this.totTransact+=perDay;
        this.depositInATM-=perDay;
    }
    public int getDepositInATM(){
        return  depositInATM;
    }
    public int getTotTransact(){
        return totTransact;
    }
}
