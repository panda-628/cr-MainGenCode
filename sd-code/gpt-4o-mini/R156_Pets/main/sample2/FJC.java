import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing a generic pet.
 */
abstract class Pet {
    private String name;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Make a noise specific to the type of pet.
     * 
     * @return The noise made by the pet.
     */
    public abstract String makeNoise();
}

/**
 * Class representing a Dog, which is a type of Pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Class representing a Cat, which is a type of Pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Class representing a House that can contain pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieve a list of all pet names in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> petNames = new ArrayList<>();
        for (Pet pet : pets) {
            petNames.add(pet.getName());
        }
        return petNames;
    }

    /**
     * Add a pet to the house.
     * 
     * @param pet The pet to be added.
     * @return false if the pet already belongs to any house; true if added.
     */
    public boolean addPet(Pet pet) {
        for (Pet existingPet : pets) {
            if (existingPet.getName().equals(pet.getName())) {
                return false; // Pet already exists in this house
            }
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    /**
     * Remove a specified pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return false if the pet does not belong to this house; true if removed.
     */
    public boolean removePet(Pet pet) {
        return pets.remove(pet);
    }

    /**
     * Retrieve a list of dogs in the house.
     * 
     * @return A list of dogs, or empty if there are none.
     */
    public List<Dog> getDogs() {
        List<Dog> dogs = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet instanceof Dog) {
                dogs.add((Dog) pet);
            }
        }
        return dogs;
    }

    /**
     * Retrieve a list of cats in the house.
     * 
     * @return A list of cats, or empty if there are none.
     */
    public List<Cat> getCats() {
        List<Cat> cats = new ArrayList<>();
        for (Pet pet : pets) {
            if (pet instanceof Cat) {
                cats.add((Cat) pet);
            }
        }
        return cats;
    }

    /**
     * Count the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-30 10:29:15
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
