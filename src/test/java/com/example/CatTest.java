package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    Feline feline;

    @Test
    public void getSoundReturnsMeow() {
        Cat cat = new Cat(feline);

        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void getFoodDelegatesToPredatorEatMeat() throws Exception {
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Мышь"));
        Cat cat = new Cat(feline);

        assertEquals(List.of("Мышь"), cat.getFood());
        Mockito.verify(feline, Mockito.times(1)).eatMeat();
    }
}
