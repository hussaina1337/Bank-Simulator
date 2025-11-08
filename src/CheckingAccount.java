public class CheckingAccount extends BankAccount{

    private int overdraftFee = 0;

    public boolean debit(int value){
        this.balance -= value;
        if (this.balance < 0){
            this.balance -= getFee();
            return true;
        }
        return true;

    }

    public void setFee(int fee){
        this.overdraftFee = fee;
    }

    public int getFee(){
        return this.overdraftFee;
    }

    public void applyInterest(){
        double amount = 0.0;
        if (this.balance > 0){
            amount = getInterestRate() * this.balance;
            this.balance += (int)amount;
        }
    }

    public String accountInfo(){
        return String.format("Type of Account : Checking\nAccount ID      : %s\nCurrent Balance : $%.2f\nInterest rate   : %.2f%%\nOverdraft Fee   : $%.2f", super.getAccountID(), (double)this.balance/100.0, super.getInterestRate()*100, (double)this.overdraftFee/100.0);
    }
}
