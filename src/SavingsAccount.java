public class SavingsAccount extends BankAccount{

    public boolean debit(int value){
        this.balance -= value;
        if(this.balance < 0){
            this.balance = 0;
            return false;
        }
        else{
            return true;
        }
    }

    public void applyInterest(){
        double amount = interestRate * this.balance;
        this.balance += amount;
    }

    public String accountInfo(){
        double bal = getBalance()/100.0;
        double ir = getInterestRate()*100;

        String info = String.format("Type of Account : Savings\nAccount ID      : %s\nCurrent Balance : $%.2f\nInterest rate   : %.2f%%", getAccountID(), bal, ir);
        return info;

    }
}