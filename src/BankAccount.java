abstract class BankAccount{

    protected String accountID = "0000-0000-0000-0000";
    protected double interestRate = 0.0;
    protected int balance = 0;

    public boolean credit(int value){
        balance += value;
        return true;
    }

    public abstract boolean debit(int value);

    public int getBalance(){
        return balance;
    }

    public String getAccountID(){
        return accountID;
    }

    public void setAccountID(String newID){
        accountID = newID;
    }

    public double getInterestRate(){
        return interestRate;
    }

    public void setInterestRate(double newIR){
        interestRate = newIR;
    }

    public abstract void applyInterest();
    public abstract String accountInfo();
}