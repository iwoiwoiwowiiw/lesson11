package com.examples.second;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    public void setUp(){
        account = new BankAccount("a","b");
    }

    @Test
    public void shouldNotBeBlockedWhenCreated() {
        assertFalse(account.isBlocked());
    }

    @Test
    public void shouldReturnZeroAmountAfterActivation() {
        BankAccount account = new BankAccount("a", "b");
        account.activate("RUB");
        assertEquals(Integer.valueOf(0), account.getAmount());
        assertEquals("RUB", account.getCurrency());
    }

    @Test
    public void shouldBeBlockedAfterBlockIsCalled(){
        account.block();
        var actualiseBlock = account.isBlocked();
        assertTrue(actualiseBlock);
    }

    @Test
    public void shouldReturnFirstNameThenSecondName(){
        var exceptedFullName = new String[]{"a","b"};
        assertArrayEquals(exceptedFullName, account.getFullName());
    }

    @Test
    public void shouldReturnNullAmountWhenNotActive(){
        assertNull(account.getCurrency());
    }
}