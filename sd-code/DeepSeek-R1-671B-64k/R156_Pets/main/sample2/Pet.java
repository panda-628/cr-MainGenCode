import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain multiple pets (dogs or cats).
 * Maintains bidirectional relationship with pets and provides methods
 * to manage pets and retrieve information.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves a list of all pet names in this house.
     * 
     * @return List of pet names, or null if no pets exist
     */
public House() {
    }
    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    /**
     * Adds a pet to this house if it doesn't belong to any house.
     * 
     * @param pet The pet to add
     * @return true if added successfully, false if pet already has a house
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from this house.
     * 
     * @param pet The pet to remove
     * @return true if removed successfully, false if pet doesn't belong here
     */
    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves pets of specific type in this house.
     * 
     * @param type Class object of pet type (Dog.class or Cat.class)
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(Class<? extends Pet> type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return Number of pets (0 if empty)
     */
    public int countPets() {
        return pets.size();
    }

    // Getter for pets (returns copy to prevent external modification)
    public List<Pet> getPets() {
        return new ArrayList<>(pets);
    }

    // Setter for pets (maintains bidirectional relationships)
    public void setPets(List<Pet> pets) {
        for (Pet pet : new ArrayList<>(this.pets)) {
            removePet(pet);
        }
        for (Pet pet : pets) {
            if (!addPet(pet)) {
                throw new IllegalArgumentException("Pet " + pet.getName() + " already has a house");
            }
        }
    }
}

/**
 * Abstract base class for pets with common properties and behaviors.
 */
public abstract class Pet {
    private String name;
    private House house;

public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the pet produce its characteristic noise.
     */
    public abstract void makeNoise();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    // Package-private setter for bidirectional relationship
    void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog with name and noise behavior.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Characteristic dog noise implementation
    }
}

/**
 * Represents a cat with name and noise behavior.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        // Characteristic cat noise implementation
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:22:36
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan
 * -DeepSeek-R1-671B-64k\R156_Pets_sample2\src\FJC.java:99: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
