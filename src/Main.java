import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner in = new Scanner(System.in);
    private static ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();

    public static void main(String[] args) {
        int menuChoice = 0;

        while (menuChoice != 9) {
            displayMainMenu();
            menuChoice = getMenuChoiceFromUser();
            handleMainMenuChoice(menuChoice);
        }
    }

    private static void displayMainMenu() {
        System.out.println("----------------------------");
        System.out.println("1) add account");
        System.out.println("2) make a credit");
        System.out.println("3) make a debit");
        System.out.println("4) transfer funds");
        System.out.println("5) view account details");
        System.out.println("6) apply monthly interest");
        System.out.println("9) exit program");
        System.out.println();
    }

    // make no changes to this method
    private static void displayAccountTypeMenu() {
        System.out.println("----------------------------");
        System.out.println("1) savings account");
        System.out.println("2) checking account");
        System.out.println("3) creditcard account");
        System.out.println("9) cancel add account");
        System.out.println();
    }

    // make no changes to this method
    private static int getMenuChoiceFromUser() {
        System.out.print("Enter menu choice ---> ");

        int menuChoice = in.nextInt();

        return menuChoice;
    }

    // make no changes to this method
    private static void handleMainMenuChoice(int menuChoice) {
        switch (menuChoice) {
            case 1: // add account
                addAccount();
                break;
            case 2: // make a credit
                makeCredit();
                break;
            case 3: // make a debit
                makeDebit();
                break;
            case 4: // transfer funds
                transferFunds();
                break;
            case 5: // view account details
                viewAccountDetails();
                break;
            case 6: // apply monthly interest
                applyMonthlyInterest();
                break;
            case 9: // exit program
                exitProgram();
                break;
            default:
                handleMenuError();
                break;
        }
    }

    // make no changes to this method
    private static void handleAccountTypeMenuChoice(int menuChoice) {
        switch (menuChoice) {
            case 1: // savings account
                addSavingsAccount();
                return;
            case 2: // checking account
                addCheckingAccount();
                return;
            case 3: // creditcard account
                addCreditcardAccount();
                return;
            case 9: // cancel add account
                break;
            default:
                handleMenuError();
                break;
        }
    }

    // make no changes to this method
    private static void handleMenuError() {
        System.out.println("*** Invalid menu choice! ***");
    }

    // make no changes to this method
    private static void exitProgram() {
        System.out.println("*** Exiting program! ***");
    }

    // make no changes to this method
    private static String getAccountIDFromUser() {
        System.out.print("Account number          : ");

        String accountNumber = in.next();

        return accountNumber;
    }

    // make no changes to this method
    private static double getInterestRateFromUser() {
        System.out.print("Interest rate           : ");

        double interestRate = in.nextDouble();

        return interestRate;
    }

    // make no changes to this method
    private static int getOverdraftFeeFromUser() {
        System.out.print("Overdraft fee (pennies) : ");

        int overdraftFee = in.nextInt();

        return overdraftFee;
    }

    // make no changes to this method
    private static int getCreditLimitFromUser() {
        System.out.print("Credit Limit (pennies)  : ");

        int creditlimit = in.nextInt();

        return creditlimit;
    }

    // make no changes to this method
    private static int getAmountFromUser() {
        System.out.print("Amount (in pennies)     : ");

        int amount = in.nextInt();

        return amount;
    }

// ==========================================
// Implement the required methods below here
// ==========================================

    private static void setBasicAccountData(BankAccount ba){
        String newID = getAccountIDFromUser();
        double newIR = getInterestRateFromUser();
        ba.setAccountID(newID);
        ba.setInterestRate(newIR);
    }

    private static void addSavingsAccount(){
        SavingsAccount account = new SavingsAccount();
        setBasicAccountData(account);
        accounts.add(account);
    }

    private static void addCheckingAccount(){
        CheckingAccount account = new CheckingAccount();
        setBasicAccountData(account);
        int overdraftFee = getOverdraftFeeFromUser();
        account.setFee(overdraftFee);
        accounts.add(account);
    }

    private static void addCreditcardAccount(){
        CreditcardAccount account = new CreditcardAccount();
        setBasicAccountData(account);
        int creditLimit = getCreditLimitFromUser();
        account.setLimit(creditLimit);
        accounts.add(account);
    }

    private static void addAccount(){
        displayAccountTypeMenu();
        int choice = getMenuChoiceFromUser();
        handleAccountTypeMenuChoice(choice);
    }

    private static void makeCredit(){
        String accountID = getAccountIDFromUser();
        int amount = getAmountFromUser();
        BankAccount account = getAccountByID(accountID);
        if (account == null){
            System.out.println("*** Credit failed - Invalid account number! ***");
        }
        else{
            account.credit(amount);
        }
    }

    private static void makeDebit(){
        String accountID = getAccountIDFromUser();
        int amount = getAmountFromUser();
        BankAccount account = getAccountByID(accountID);
        if (account == null){
            System.out.println("*** Debit failed - Invalid account number! ***");
        }
        else{
            boolean debitAttempt = account.debit(amount);
            if(!debitAttempt){
                System.out.println("*** Debit failed - Insufficient funds or credit! ***");
            }
        }
    }
    private static BankAccount getAccountByID(String accountID){
        for (BankAccount account : accounts){
            if (account.getAccountID().equals(accountID)){
                return account;
            }
        }
        return null;
    }
    private static void transferFunds(){
        String accountDebit = getAccountIDFromUser();
        String accountCredit = getAccountIDFromUser();
        int amount = getAmountFromUser();
        BankAccount accD = getAccountByID(accountDebit);
        BankAccount accC = getAccountByID(accountCredit);
        if (accC == null || accD == null){
            System.out.println("*** Transfer failed - Invalid account number! ***");
        }
        else if (accD.getBalance() < amount){
            System.out.println("*** Transfer failed - Insufficient funds! ***");
        }
        else{
            accD.debit(amount);
            accC.credit(amount);
        }
    }

    private static void viewAccountDetails(){
        String accountID = getAccountIDFromUser();
        BankAccount ba = getAccountByID(accountID);
        if (ba == null){
            System.out.println("*** Operation failed - Invalid account number! ***");
        }
        else{
            System.out.println(ba.accountInfo());
        }
    }

    private static void applyMonthlyInterest(){
        for (BankAccount account : accounts){
            account.applyInterest();
        }
    }

}
