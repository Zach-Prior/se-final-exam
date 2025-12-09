package tests;

import animals.AnimalType;
import animals.petstore.pet.types.Snake;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class SnakeTests {

    @Test
    public void testConstructorBasicFields() {
        Snake s = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.MALE, true);

        assertEquals(PetType.SNAKE, s.getPetType());
        assertEquals(AnimalType.DOMESTIC, s.getAnimalType());
        assertEquals(Skin.SCALES, s.getSkinType());
        assertEquals(Gender.MALE, s.getGender());
        assertTrue(s.isVenomous());
        assertEquals(Breed.UNKNOWN, s.getBreed());
        assertEquals(BigDecimal.ZERO, s.getCost());
        assertEquals(0, s.getPetStoreId());
    }

    @Test
    public void testConstructorWithCost() {
        Snake s = new Snake(AnimalType.FARM, Skin.SCALES, Gender.FEMALE, false,
                new BigDecimal("25.99"));

        assertEquals(new BigDecimal("25.99"), s.getCost());
        assertFalse(s.isVenomous());
    }

    @Test
    public void testConstructorWithCostAndStoreId() {
        Snake s = new Snake(AnimalType.WILD, Skin.SCALES, Gender.MALE, true,
                new BigDecimal("100.00"), 5);

        assertEquals(5, s.getPetStoreId());
        assertEquals(AnimalType.WILD, s.getAnimalType());
        assertEquals(new BigDecimal("100.00"), s.getCost());
    }

    @Test
    public void testSetVenomous() {
        Snake s = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.FEMALE, false);
        assertFalse(s.isVenomous());

        s.setVenomous(true);
        assertTrue(s.isVenomous());

        s.setVenomous(false);
        assertFalse(s.isVenomous());
    }

    @Test
    public void testSpeakDomestic() {
        Snake s = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.MALE, false);
        assertEquals("The snake goes hiss! hiss!", s.speak());
    }

    @Test
    public void testSpeakWild() {
        Snake s = new Snake(AnimalType.WILD, Skin.SCALES, Gender.MALE, false);
        assertEquals("The snake goes SSSSS!", s.speak());
    }

    @Test
    public void testSpeakFarm() {
        Snake s = new Snake(AnimalType.FARM, Skin.SCALES, Gender.FEMALE, false);
        assertEquals("The snake goes hisss!", s.speak());
    }

    @Test
    public void testSpeakUnknownAnimalType() {
        Snake s = new Snake(AnimalType.UNKNOWN, Skin.SCALES, Gender.FEMALE, false);
        // PetType.SNAKE.speak = "Psss"
        assertEquals("The snake goes Psss! Psss!", s.speak());
    }

    @Test
    public void testToStringContainsAllFields() {
        Snake s = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.MALE, true,
                new BigDecimal("10.00"), 7);

        String output = s.toString();

        assertTrue(output.contains("The snake is DOMESTIC"));
        assertTrue(output.contains("This snake is venomous"));
        assertTrue(output.contains("The snake goes hiss! hiss!"));
        assertTrue(output.contains("PetType: SNAKE") || output.contains("SNAKE"));
        assertTrue(output.contains("10.00"));
        assertTrue(output.contains("7"));
    }

    @Test
    public void testBreedAlwaysUnknown() {
        Snake s = new Snake(AnimalType.DOMESTIC, Skin.SCALES, Gender.MALE, true);
        assertEquals(Breed.UNKNOWN, s.getBreed());
    }
}