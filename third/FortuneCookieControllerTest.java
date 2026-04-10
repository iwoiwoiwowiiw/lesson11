package com.examples.third;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FortuneCookieControllerTest {

    private static FortuneCookieController goodFactoryController;
    private static FortuneCookieController badFactoryController;


    @BeforeAll
    public static void BeforeAll() {
        goodFactoryController = new FortuneCookieController(FortuneCookieController.create(true));
        badFactoryController = new FortuneCookieController(FortuneCookieController.create(false));
    }

    @Test
    public void shouldReturnPositiveFortune() {
        var actualise = goodFactoryController.tellFortune();
        assertEquals("positive", actualise.getFortuneText());
    }

    @Test
    public void shouldReturnNegativeFortune() {
        var actualise = badFactoryController.tellFortune();
        assertEquals("negative", actualise.getFortuneText());
    }
}