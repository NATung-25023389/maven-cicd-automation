package com.student.assignment;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    @DisplayName("Kiểm tra nạp tiền vào tài khoản")
    void testDeposit() {
        BankAccount account = new BankAccount(1000);
        account.deposit(500);
        assertEquals(1500, account.getBalance(), "Số dư sau khi nạp phải là 1500");
    }

    @Test
    @DisplayName("Kiểm tra rút tiền hợp lệ")
    void testWithdrawSuccess() {
        BankAccount account = new BankAccount(1000);
        boolean result = account.withdraw(400);
        assertTrue(result);
        assertEquals(600, account.getBalance());
    }

    @Test
    @DisplayName("Kiểm tra rút tiền quá số dư (Gây lỗi logic để test CI)")
    void testWithdrawOverdraft() {
        BankAccount account = new BankAccount(1000);
        boolean result = account.withdraw(2000);
        assertFalse(result, "Không được phép rút quá số dư");
        assertEquals(1000, account.getBalance());
    }
}