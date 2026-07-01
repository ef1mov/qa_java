package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {

    @Test
    public void eatMeatReturnsPredatorFood() throws Exception {
        Feline feline = new Feline();

        List<String> actualFood = feline.eatMeat();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), actualFood);
    }

    @Test
    public void getFamilyReturnsFelineFamily() {
        Feline feline = new Feline();

        String actualFamily = feline.getFamily();

        assertEquals("Кошачьи", actualFamily);
    }

    @Test
    public void getKittensReturnsOneKittenByDefault() {
        Feline feline = new Feline();

        int actualKittensCount = feline.getKittens();

        assertEquals(1, actualKittensCount);
    }
}
