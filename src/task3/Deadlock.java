package task3;

import java.util.Arrays;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Deadlock {
        private double[] accounts;
        private Lock lock = new ReentrantLock();
        private Condition condition = lock.newCondition();

        public Deadlock(int capacity, double balance) {
            this.accounts = new double[capacity];
            Arrays.fill(accounts, balance);
        }

        public void transfer(int from, int to, double amount) {

            while (accounts[from] < amount) {
                try {
                    condition.await();
                } catch (InterruptedException | IllegalMonitorStateException e) {
                    System.out.println(e.getMessage());
                }
            }
            lock.lock();

            try {
                accounts[from] -= amount;
                accounts[to] += amount;
                condition.signalAll();
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            } finally {
                lock.unlock();
            }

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

