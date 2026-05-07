import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.example.BankAccount;
import org.junit.jupiter.api.DisplayName;

public class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("123456", "Tuan", 500.0);
    }

    @Test
    void testDepositValid() {
        account.deposit(100.0);
        assertEquals(600.0, account.getBalance());
    }

    @Test
    void testDepositMinimumPositive() {
        account.deposit(0.01);
        assertEquals(500.01, account.getBalance());
    }

    @Test
    void testDepositZero() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
    }

    @Test
    void testDepositNegative() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50.0));
    }

    @Test
    void testWithdrawValid() {
        boolean result = account.withdraw(200.0);
        assertTrue(result);
        assertEquals(300.0, account.getBalance());
    }

    @Test
    void testWithdrawAllBalance() {
        boolean result = account.withdraw(500.0);
        assertTrue(result);
        assertEquals(0.0, account.getBalance());
    }

    @Test
    void testWithdrawOverBalance() {
        boolean result = account.withdraw(600.0);
        assertFalse(result);
        assertEquals(400.0, account.getBalance());
    }

    @Test
    void testWithdrawJustOverBalance() {
        assertFalse(account.withdraw(500.01));
    }

    @Test
    void testWithdrawZero() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
    }

    @Test
    void testAccountConsistencySequence() {
        BankAccount account1 = new BankAccount("999", "Test User");
        assertEquals(0.0, account1.getBalance());

        account1.deposit(500.0);
        assertEquals(500.0, account1.getBalance());

        boolean step3 = account1.withdraw(200.0);
        assertTrue(step3);
        assertEquals(300.0, account1.getBalance());

        boolean step4 = account1.withdraw(400.0);
        assertFalse(step4);

        assertEquals(300.0, account1.getBalance());
    }
}