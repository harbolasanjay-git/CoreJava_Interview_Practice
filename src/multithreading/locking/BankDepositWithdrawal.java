package multithreading.locking;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    public double balance;
    private Lock lock;

    public BankAccount() {
        this.balance = 0.0;
        this.lock = new ReentrantLock();
    }

    public void Deposit(double amount) {
        lock.lock();
        try {
            balance = balance + amount;
            System.out.println("Amount Deposited : " +amount);
            System.out.println("Balance after deposit : " + balance);
        } finally {
            lock.unlock();
        }
    }

    public void Withdrawal(double amount) {
        lock.lock();
        try {
            System.out.println("### Requested for "+amount +" withdrawal!!");
            if(balance<amount) {
                System.out.println("Insufficient account balance for withdrawal, Withdrawal request has been regretted!");
            }
            else {
                balance = balance - amount;
                System.out.println("Withdrawal amount : " + amount);
                System.out.println("Balance after withdrawal : " + balance);
            }
        } finally {
            lock.unlock();
        }
    }
}

public class BankDepositWithdrawal {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        Thread threadDeposit1 = new Thread(()->account.Deposit(1000));
        Thread threadDeposit2 = new Thread(()->account.Deposit(500));
        Thread threadWithdrawal1 = new Thread(()->account.Withdrawal(500));
        Thread threadWithdrawal2 = new Thread(()->account.Withdrawal(1500));

        threadDeposit1.start();
        threadWithdrawal2.start();
        threadDeposit2.start();
        threadWithdrawal1.start();
    }
}
