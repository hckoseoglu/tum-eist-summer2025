package de.tum.in.ase.eist.restaurant.profitCalculation.dead;

import java.util.concurrent.locks.ReentrantLock;

public class BusinessSoftwareEngineer {
    private String name;
    private int balance;
    private BusinessSoftwareEngineer partner;
    private ReentrantLock lock;

    public BusinessSoftwareEngineer(String name) {
        this.name = name;
        this.balance = 0;
        lock = new ReentrantLock();
    }

    public void setPartner(BusinessSoftwareEngineer partner) {
        this.partner = partner;
    }

    public String getName() {
        return name;
    }

    public synchronized int getBalance() {
        return balance;
    }

    public synchronized void sellDish(int price) {
        balance += price / 2;
        partner.addMoney(price / 2);
    }

    public synchronized void addMoney(int amount) {
        balance += amount;
    }
}
