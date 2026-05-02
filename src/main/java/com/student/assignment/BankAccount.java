package com.student.assignment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {
    // Khai báo Logger
    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
        logger.info("Khởi tạo tài khoản với số dư: {} VNĐ", initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            logger.info("Nạp tiền thành công: +{} VNĐ. Số dư hiện tại: {}", amount, balance);
        } else {
            logger.error("Nạp tiền thất bại: Số tiền {} không hợp lệ", amount);
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance -= amount;
            logger.info("Rút tiền thành công: -{} VNĐ. Số dư còn lại: {}", amount, balance);
            return true;
        } else {
            logger.warn("Rút tiền thất bại: Số dư không đủ hoặc số tiền {} không hợp lệ", amount);
            return false;
        }
    }

    public double getBalance() {
        return balance;
    }
}
