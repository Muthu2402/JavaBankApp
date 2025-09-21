package BankApp;

public class BankAccount {
  private String accountHolder;
  private long accountNumber;
  private String accountType;
  private double balance;

  public BankAccount(String accountHolder, long accountNumber, String accountType, double initialDeposit) {
    this.accountHolder = accountHolder;
    this.accountNumber = accountNumber;
    this.accountType = accountType;
    this.balance = initialDeposit;
  }

  public long getAccountNumber() {
    return accountNumber;
  }

  public void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
      System.out.println("Rs." + amount + " deposited successfully.");
    } else {
      System.out.println("Invalid deposit amount.");
    }
  }

  public void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
      balance -= amount;
      System.out.println("Rs." + amount + " withdrawn successfully.");
    } else {
      System.out.println("Insufficient balance or invalid amount.");
    }
  }

  public void displayAccount() {
    System.out.println("----- Account Info -----");
    System.out.println("Holder Name  : " + accountHolder);
    System.out.println("Account No   : " + accountNumber);
    System.out.println("Type         : " + accountType);
    System.out.println("Balance      : " + balance);
    System.out.println();
  }
}
