package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(MockitoJUnitRunner.class)
public class AlexLionTest {

    @Mock
    Predator predator;

    @Test
    public void alexIsAlwaysMale() throws Exception {
        AlexLion alex = new AlexLion(predator);

        assertTrue(alex.doesHaveMane());
    }

    @Test
    public void alexHasNoKittens() throws Exception {
        AlexLion alex = new AlexLion(predator);

        assertEquals(0, alex.getKittens());
        Mockito.verify(predator, Mockito.never()).getKittens();
    }

    @Test
    public void getFriendsReturnsMadagascarFriends() throws Exception {
        AlexLion alex = new AlexLion(predator);

        assertEquals(List.of("Марти", "Глория", "Мелман"), alex.getFriends());
    }

    @Test
    public void getPlaceOfLivingReturnsNewYorkZoo() throws Exception {
        AlexLion alex = new AlexLion(predator);

        assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void getFoodDelegatesToPredator() throws Exception {
        Mockito.when(predator.eatMeat()).thenReturn(List.of("Мясо"));
        AlexLion alex = new AlexLion(predator);

        assertEquals(List.of("Мясо"), alex.getFood());
    }
}
