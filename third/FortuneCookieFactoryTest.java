package com.examples.third;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class FortuneCookieFactoryTest {
    private static FortuneCookieFactory factory;

    @BeforeEach
    public void beforeEach() {
        var isFortune = new FortuneConfig(true);
        ArrayList<String> positive = new ArrayList<>();
        positive.add("positive");
        ArrayList<String> negative = new ArrayList<>();
        negative.add("negative");
        factory = new FortuneCookieFactory(
                isFortune,
                positive,
                negative
        );
        factory.bakeFortuneCookie();
    }

    @Test
    public void shouldIncrementCountByOneAfterOneCookieBaked() {
        assertEquals(1, factory.getCookiesBaked());
    }
    @Test
    public void shouldIncrementCountByTwoAfterTwoCookiesBaked() {
        factory.bakeFortuneCookie();
        assertEquals(2, factory.getCookiesBaked());
    }
    @Test
    public void shouldSetCounterToZeroAfterResetCookieCreatedCall() {
        factory.resetCookiesCreated();
        assertEquals(0, factory.getCookiesBaked());
    }
}