package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CurrencyTest {
    Currency SEK, DKK, NOK, EUR;

    @Before
    public void setUp() throws Exception {
        /* Setup currencies with exchange rates */
        SEK = new Currency("SEK", 0.15);
        DKK = new Currency("DKK", 0.20);
        EUR = new Currency("EUR", 1.5);
    }

    @Test
    public void testGetName() {
        assertEquals("SEK", SEK.getName());
        assertEquals("DKK", DKK.getName());
        assertEquals("EUR", EUR.getName());
    }

    @Test
    public void testGetRate() {
        assertEquals(0.15, SEK.getRate(), 0.0001);
        assertEquals(0.20, DKK.getRate(), 0.0001);
        assertEquals(1.5, EUR.getRate(), 0.0001);
    }

    @Test
    public void testSetRate() {
        SEK.setRate(0.35);
        assertEquals(0.35, SEK.getRate(), 0.0001);
    }

    @Test
    public void testGlobalValue() {
        // 100 SEK * 0.15 = 15 Universal
        assertEquals(Integer.valueOf(15), SEK.universalValue(100));
        // 100 EUR * 1.5 = 150 Universal
        assertEquals(Integer.valueOf(150), EUR.universalValue(100));
    }

    @Test
    public void testValueInThisCurrency() {
        // 10 EUR is 15 Universal.
        // 15 Universal in SEK (0.15) => 100 SEK.
        assertEquals(Integer.valueOf(100), SEK.valueInThisCurrency(10, EUR));
    }
}
