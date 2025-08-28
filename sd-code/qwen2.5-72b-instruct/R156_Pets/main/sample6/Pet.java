import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructs a new House with an empty list of pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names living in this house.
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
     * Adds a pet to this house.
     * 
     * @param pet The pet to add.
     * @return True if the pet is added successfully, false if the pet already
     *         belongs to a house.
     */
    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null || pet.getName() == null) {
            return false; // Pet already belongs to a house
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a pet from this house.
     * 
     * @param pet The pet to remove.
     * @return True if the pet is removed successfully, false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (!pets.contains(pet)) {
            return false; // Pet does not belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves a list of pets of a specific type living in this house.
     * 
     * @param type The type of pet (e.g., Dog.class or Cat.class).
     * @return A list of pets of the specified type, or an empty list if none exist.
     */
    public List<Pet> getPetsByType(Class<? extends Pet> type) {
        List<Pet> filteredPets = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.isInstance(pet)) {
                filteredPets.add(pet);
            }
        }
        return filteredPets;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are no pets.
     */
    public int getPetCount() {
        return pets.size();
    }

    /**
     * Retrieves the list of pets in this house.
     * 
     * @return The list of pets.
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Sets the list of pets in this house.
     * 
     * @param pets The list of pets to set.
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Abstract class representing a generic pet.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Constructs a new Pet with a given name.
     * 
     * @param name The name of the pet.
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Makes the pet produce its specific noise.
     * 
     * @return A string representing the noise made by the pet.
     */
    public abstract String makeNoise();

    /**
     * Retrieves the name of the pet.
     * 
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the house the pet belongs to.
     * 
     * @return The house the pet belongs to, or null if it has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house the pet belongs to.
     * 
     * @param house The house to set.
     */
    public void setHouse(House house) {
        this.house = house;
    }
}

/**
 * Represents a dog, a specific type of pet.
 */
class Dog extends Pet {
    /**
     * Constructs a new Dog with a given name.
     * 
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog bark.
     * 
     * @return A string representing the dog's bark.
     */
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a specific type of pet.
 */
class Cat extends Pet {
    /**
     * Constructs a new Cat with a given name.
     * 
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat meow.
     * 
     * @return A string representing the cat's meow.
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 10:04:34
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-
 * instruct\R156_Pets_sample6\src\FJC.java:103: 错误: 类 Pet 是公共的, 应在名为 Pet.java
 * 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
