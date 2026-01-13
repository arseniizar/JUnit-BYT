package b_Money;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AccountTest {
    Currency SEK, DKK;
    Bank Nordea;
    Bank DanskeBank;
    Bank SweBank;
    Account testAccount;

    @Before
    public void setUp() throws Exception {
        SEK = new Currency("SEK", 0.15);
        SweBank = new Bank("SweBank", SEK);
        SweBank.openAccount("Alice");
        testAccount = new Account("Hans", SEK);
        testAccount.deposit(new Money(10000000, SEK));

        SweBank.deposit("Alice", new Money(1000000, SEK));
    }

    @Test
    public void testAddRemoveTimedPayment() {
        Money m = new Money(100, SEK);
        testAccount.addTimedPayment("id1", 10, 10, m, SweBank, "Alice");
        assertTrue(testAccount.timedPaymentExists("id1"));

        testAccount.removeTimedPayment("id1");
        assertFalse(testAccount.timedPaymentExists("id1"));
    }

    @Test
    public void testTimedPayment() throws AccountDoesNotExistException {
        // Start balance 10,000,000. Transfer 100.
        Money m = new Money(100, SEK);
        testAccount.addTimedPayment("id1", 10, 0, m, SweBank, "Alice");

        testAccount.tick();

        // Should have deducted 100 once.
        assertEquals(Integer.valueOf(9999900), testAccount.getBalance().getAmount());

        // Alice should have received 100
        assertEquals(Integer.valueOf(1000100), SweBank.getBalance("Alice"));
    }

    @Test
    public void testAddWithdraw() {
        testAccount.withdraw(new Money(5000000, SEK));
        assertEquals(Integer.valueOf(5000000), testAccount.getBalance().getAmount());

        testAccount.deposit(new Money(1000000, SEK));
        assertEquals(Integer.valueOf(6000000), testAccount.getBalance().getAmount());
    }

    @Test
    public void testGetBalance() {
        assertEquals(Integer.valueOf(10000000), testAccount.getBalance().getAmount());
    }
}
