package task1;

import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RaceCondition {
    private double[] accounts;
    private Lock lock = new ReentrantLock();

    public RaceCondition(int capacity, double balance) {
        this.accounts = new double[capacity];
        Arrays.fill(accounts, balance);
    }

    public void transfer(int from, int to, double amount) {

        while (accounts[from] < amount) {
            try {
            } catch (IllegalMonitorStateException e) {
                System.out.println(e.getMessage());
            }
        }
        lock.lock();

        try {
            accounts[from] -= amount;
            accounts[to] += amount;
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
            lock.unlock();

        System.out.printf("from %f to %f  -->  amount %f    ", accounts[from], accounts[to], amount);
        System.out.printf("Total balance: %f \n", getAllBalance());

    }

    public double getAllBalance() {
        double summa = 0;
        for (double balance : accounts) {
            summa += balance;
        }
        return summa;
    }

}
