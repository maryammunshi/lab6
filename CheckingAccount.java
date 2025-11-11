
/*
 * Class: CMSC203
 * Lab: 6 
 * Student: Maryam Munshi
 * File: CheckingAccount.java
 */
public class CheckingAccount extends BankAccount {

    private static final double FEE = 0.15;

    public CheckingAccount(String name, double amount) {
        super(name, amount);
        setAccountNumber(getAccountNumber() + "-10");
    }

    @Override
    public boolean withdraw(double amount) {
        double total = amount + FEE;
        return super.withdraw(total);
    }
}
