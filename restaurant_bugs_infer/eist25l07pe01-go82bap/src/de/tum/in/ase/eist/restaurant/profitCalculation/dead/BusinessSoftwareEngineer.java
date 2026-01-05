package de.tum.in.ase.eist.restaurant.profitCalculation.dead;

import java.util.concurrent.locks.ReentrantLock;

public class BusinessSoftwareEngineer {
    private String name;
    private int balance;
    private BusinessSoftwareEngineer partner;
    private ReentrantLock lock;

    public BusinessSoftwareEngineer(String name) {
        lock = new ReentrantLock();
        this.name = name;
        this.balance = 0;
    }

    public void setPartner(BusinessSoftwareEngineer partner) {
        this.partner = partner;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        lock.lock();
        try {
            return balance;
        }
        finally {
            lock.unlock();
        }
    }

    public synchronized void sellDish(int price) {
        balance += price / 2;
        partner.addMoney(price / 2);
    }

    public synchronized void addMoney(int amount) {
        balance += amount;
    }
}
