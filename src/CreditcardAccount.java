public class CreditcardAccount extends BankAccount{
    private int limit = 0;

    public boolean debit(int value){
        if (balance - value >= -limit){
            this.balance -= value;
            return true;
        }
        else{
            return false;
        }
    }

    public void setLimit (int newLimit){
        this.limit = newLimit;
    }

    public int getLimit(){
        return this.limit;
    }

    public void applyInterest(){
        if (balance < 0){
            double amount = this.interestRate * this.balance;
            balance += amount;
        }
    }

    public String accountInfo(){
        return String.format("Type of Account : Creditcard\nAccount ID      : %s\nCurrent Balance : $%.2f\nInterest rate   : %.2f%%\nCredit Limit    : $%.2f", accountID, Math.abs((double)balance/100.0), interestRate * 100, (double) limit/100.0);
    }
}