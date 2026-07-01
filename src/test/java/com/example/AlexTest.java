package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;

public class AlexTest {

    @Test
    public void getFriendsReturnsAlexFriends() throws Exception {
        Feline feline = mock(Feline.class);
        Alex alex = new Alex(feline);

        List<String> actualFriends = alex.getFriends();

        assertEquals(List.of("Марти", "Глория", "Мелман"), actualFriends);
    }

    @Test
    public void getPlaceOfLivingReturnsNewYorkZoo() throws Exception {
        Feline feline = mock(Feline.class);
        Alex alex = new Alex(feline);

        String actualPlaceOfLiving = alex.getPlaceOfLiving();

        assertEquals("Нью-Йоркский зоопарк", actualPlaceOfLiving);
    }

    @Test
    public void getKittensReturnsZero() throws Exception {
        Feline feline = mock(Feline.class);
        Alex alex = new Alex(feline);

        int actualKittensCount = alex.getKittens();

        assertEquals(0, actualKittensCount);
    }

    @Test
    public void constructorCreatesMaleLion() throws Exception {
        Feline feline = mock(Feline.class);

        Alex alex = new Alex(feline);

        assertTrue(alex.doesHaveMane());
    }
}
