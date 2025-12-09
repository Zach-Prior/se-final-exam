package animals.petstore.pet.types;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;

import java.math.BigDecimal;

public class Snake extends Pet implements PetImpl {

    /* Properties */
    private boolean venomous;

    /**
     * Constructor
     * @param animalType whether the snake is domestic, wild, farm, etc.
     * @param skinType the skin type of the snake
     * @param gender the gender of the snake
     * @param venomous whether the snake is venomous
     */
    public Snake(AnimalType animalType, Skin skinType, Gender gender, boolean venomous) {
        this(animalType, skinType, gender, venomous, new BigDecimal(0));
    }

    /**
     * Constructor including cost
     */
    public Snake(AnimalType animalType, Skin skinType, Gender gender, boolean venomous, BigDecimal cost) {
        this(animalType, skinType, gender, venomous, cost, 0);
    }

    /**
     * Full constructor including pet store id
     */
    public Snake(AnimalType animalType, Skin skinType, Gender gender, boolean venomous, BigDecimal cost, int petStoreId) {
        super(PetType.SNAKE, cost, gender, petStoreId);
        super.skinType = skinType;
        super.animalType = animalType;
        this.venomous = venomous;
    }

    /**
     * Whether the snake is venomous
     */
    public boolean isVenomous() {
        return venomous;
    }

    public void setVenomous(boolean venomous) {
        this.venomous = venomous;
    }


    @Override
    public Breed getBreed() {
        return Breed.UNKNOWN;
    }

    /**
     * Snake sound depends on AnimalType
     */
    public String speak() {
        String language;

        switch (animalType) {
            case DOMESTIC:
                language = "The snake goes hiss! hiss!";
                break;
            case WILD:
                language = "The snake goes SSSSS!";
                break;
            case FARM:
                language = "The snake goes hisss!";
                break;
            default:
                // fallback uses PetType speak sound — here "Psss"
                language = "The snake goes " + super.getPetType().speak + "! " + super.getPetType().speak + "!";
        }

        return language;
    }

    private String describeVenom() {
        return venomous
                ? "This snake is venomous!"
                : "This snake is not venomous.";
    }

    @Override
    public String toString() {
        return super.toString() +
                "The snake is " + super.animalType + "!\n" +
                describeVenom() + "\n" +
                speak();
    }
}