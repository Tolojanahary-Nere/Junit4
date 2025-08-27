package fr.emse.test;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class MoneyBagTest {
    private Money f12CHF;
    private Money f14CHF;
    private Money f7USD;
    private Money f21USD;
    private MoneyBag fMB1;
    private MoneyBag fMB2;

    @Before
    public void setUp() {
        f12CHF = new Money(12, "CHF");
        f14CHF = new Money(14, "CHF");
        f7USD = new Money(7, "USD");
        f21USD = new Money(21, "USD");
        fMB1 = new MoneyBag(new Money[]{f12CHF, f7USD});
        fMB2 = new MoneyBag(new Money[]{f14CHF, f21USD});
    }

    @Test
    public void testBagEquals() {
        assertTrue(!fMB1.equals(null));
        assertEquals(fMB1, fMB1);
        assertTrue(!fMB1.equals(f12CHF));
        assertTrue(!f12CHF.equals(fMB1));
        assertTrue(!fMB1.equals(fMB2));
    }

    @Test
    public void testMixedSimpleAdd() {
        // [12 CHF] + [7 USD] == {[12 CHF][7 USD]}
        Money[] expectedBag = { f12CHF, f7USD };
        MoneyBag expected = new MoneyBag(expectedBag);

        assertEquals(expected, f12CHF.add(f7USD));
    }

    @Test
    public void testBagSimpleAdd() {
        // {[12 CHF][7 USD]} + [14 CHF] == {[26 CHF][7 USD]}
        Money[] expectedBag = { new Money(26, "CHF"), f7USD };
        MoneyBag expected = new MoneyBag(expectedBag);

        assertEquals(expected, fMB1.add(f14CHF));
    }

    @Test
    public void testSimpleBagAdd() {
        // [14 CHF] + {[12 CHF][7 USD]} == {[26 CHF][7 USD]}
        Money[] expectedBag = { new Money(26, "CHF"), f7USD };
        MoneyBag expected = new MoneyBag(expectedBag);

        assertEquals(expected, f14CHF.add(fMB1));
    }

    @Test
    public void testBagBagAdd() {
        // {[12 CHF][7 USD]} + {[14 CHF][21 USD]} == {[26 CHF][28 USD]}
        Money[] expectedBag = { new Money(26, "CHF"), new Money(28, "USD") };
        MoneyBag expected = new MoneyBag(expectedBag);

        assertEquals(expected, fMB1.add(fMB2));
    }

    @Test
    public void testSimplify() {
        // {[12 CHF][7 USD]} + [-12 CHF] == [7 USD]
        Money minus12CHF = new Money(-12, "CHF");
        IMoney result = fMB1.add(minus12CHF);

        assertEquals(new Money(7, "USD"), result);
    }
}
