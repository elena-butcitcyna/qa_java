package com.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AnimalTest {

    private final Animal animal = new Animal();

    @Test
    public void getFamilyReturnsGeneralDescription() {
        assertEquals(
                "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи",
                animal.getFamily()
        );
    }

    @Test(expected = Exception.class)
    public void getFoodWithUnknownKindThrowsException() throws Exception {
        animal.getFood("Неизвестно");
    }
}
