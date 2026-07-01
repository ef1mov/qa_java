package com.example;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class CatTest {

    @Test
    public void getSoundReturnsMeow() {
        Feline feline = mock(Feline.class);
        Cat cat = new Cat(feline);

        String actualSound = cat.getSound();

        assertEquals("Мяу", actualSound);
    }

    @Test
    public void getFoodReturnsPredatorFood() throws Exception {
        Feline feline = mock(Feline.class);
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);
        Cat cat = new Cat(feline);

        List<String> actualFood = cat.getFood();

        assertEquals(expectedFood, actualFood);
        verify(feline).eatMeat();
    }
}
