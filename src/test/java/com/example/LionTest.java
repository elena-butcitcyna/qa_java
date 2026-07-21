package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Predator predator;

    @Test
    public void maleLionHasMane() throws Exception {
        Lion lion = new Lion("Самец", predator);

        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void femaleLionHasNoMane() throws Exception {
        Lion lion = new Lion("Самка", predator);

        assertFalse(lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void unknownSexThrowsException() throws Exception {
        new Lion("Неизвестно", predator);
    }

    @Test
    public void getKittensDelegatesToPredator() throws Exception {
        Mockito.when(predator.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", predator);

        assertEquals(3, lion.getKittens());
    }

    @Test
    public void getFoodDelegatesToPredator() throws Exception {
        Mockito.when(predator.eatMeat()).thenReturn(List.of("Мясо"));
        Lion lion = new Lion("Самец", predator);

        assertEquals(List.of("Мясо"), lion.getFood());
        Mockito.verify(predator, Mockito.times(1)).eatMeat();
    }
}
