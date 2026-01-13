package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BankTest {
    Currency SEK, DKK;
    Bank SweBank, Nordea, DanskeBank;

    @Before
    public void setUp() throws Exception {
        DKK = new Currency("DKK", 0.20);
        SEK = new Currency("SEK", 0.15);
        SweBank = new Bank("SweBank", SEK);
        Nordea = new Bank("Nordea", SEK);
        DanskeBank = new Bank("DanskeBank", DKK);
        SweBank.openAccount("Ulrika");
        SweBank.openAccount("Bob");
        Nordea.openAccount("Bob");
        DanskeBank.openAccount("Gertrud");
    }

    @Test
    public void testGetName() {
        assertEquals("SweBank", SweBank.getName());
        assertEquals("Nordea", Nordea.getName());
    }

    @Test
    public void testGetCurrency() {
        assertEquals(SEK, SweBank.getCurrency());
        assertEquals(DKK, DanskeBank.getCurrency());
    }

    @Test
    public void testOpenAccount() throws AccountExistsException, AccountDoesNotExistException {
        try {
            SweBank.openAccount("Ulrika");
            fail("Account already exists, should throw exception");
        } catch (AccountExistsException e) {
            // Expected
        }

        SweBank.openAccount("NewAccount");
        assertEquals("New account should have 0 balance", Integer.valueOf(0), SweBank.getBalance("NewAccount"));
    }

    @Test
    public void testDeposit() throws AccountDoesNotExistException {
        SweBank.deposit("Bob", new Money(1000, SEK));
        assertEquals(Integer.valueOf(1000), SweBank.getBalance("Bob"));

        try {
            SweBank.deposit("NonExistent", new Money(1000, SEK));
            fail("Should throw AccountDoesNotExistException");
        } catch (AccountDoesNotExistException e) {
            // Expected
        }
    }

    @Test
    public void testWithdraw() throws AccountDoesNotExistException {
        SweBank.deposit("Bob", new Money(2000, SEK));
        SweBank.withdraw("Bob", new Money(1000, SEK));
        assertEquals(Integer.valueOf(1000), SweBank.getBalance("Bob"));

        try {
            SweBank.withdraw("NonExistent", new Money(1000, SEK));
            fail("Should throw AccountDoesNotExistException");
        } catch (AccountDoesNotExistException e) {
            // Expected
        }
    }

    @Test
    public void testGetBalance() throws AccountDoesNotExistException {
        assertEquals(Integer.valueOf(0), SweBank.getBalance("Bob"));
        SweBank.deposit("Bob", new Money(500, SEK));
        assertEquals(Integer.valueOf(500), SweBank.getBalance("Bob"));
    }

    @Test
    public void testTransfer() throws AccountDoesNotExistException {
        // Transfer between different banks
        SweBank.deposit("Bob", new Money(1000, SEK));
        SweBank.transfer("Bob", DanskeBank, "Gertrud", new Money(1000, SEK));

        assertEquals(Integer.valueOf(0), SweBank.getBalance("Bob"));
        // 1000 SEK = 150 Universal. 150 Univ in DKK (0.2) = 750 DKK.
        assertEquals(Integer.valueOf(750), DanskeBank.getBalance("Gertrud"));

        // Transfer same bank
        SweBank.deposit("Bob", new Money(1000, SEK));
        SweBank.transfer("Bob", "Ulrika", new Money(1000, SEK));
        assertEquals(Integer.valueOf(0), SweBank.getBalance("Bob"));
        assertEquals(Integer.valueOf(1000), SweBank.getBalance("Ulrika"));
    }

    @Test
    public void testTimedPayment() throws AccountDoesNotExistException {
        SweBank.deposit("Bob", new Money(1000, SEK));

        // Pay immediately (next=0)
        SweBank.addTimedPayment("Bob", "pay1", 10, 0, new Money(100, SEK), SweBank, "Ulrika");

        SweBank.tick();

        assertEquals(Integer.valueOf(900), SweBank.getBalance("Bob"));
        assertEquals(Integer.valueOf(100), SweBank.getBalance("Ulrika"));
    }
}
