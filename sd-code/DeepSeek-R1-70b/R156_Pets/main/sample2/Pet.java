import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet that can be either a Dog or a Cat.
 */
public abstract class Pet {
    private String name;
    private House house;

public Pet() {
        this.house = null;
    }
    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet's specific noise.
     * 
     * @return The noise made by the pet.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog, a type of Pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "woof";
    }
}

/**
 * Represents a cat, a type of Pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "meow";
    }
}

/**
 * Represents a house that can contain multiple pets.
 */
class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    /**
     * Adds a pet to this house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was successfully added; false if the pet already
     *         belongs to another house or is already in this house.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pet.getHouse() != null || pets.contains(pet)) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from this house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was successfully removed; false if the pet does not
     *         belong to this house.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retrieves a list of all pet names in this house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getListOfPetNames() {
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
     * Retrieves a list of pets of a specific type (dog or cat) in this house.
     * 
     * @param type The type of pet, either "dog" or "cat".
     * @return A list of pets of the specified type, or an empty list if none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type == null) {
            return result;
        }
        type = type.toLowerCase();
        for (Pet pet : pets) {
            if ((type.equals("dog") && pet instanceof Dog) || (type.equals("cat") && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int getPetCount() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:00:23
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample2\src\FJC.java:7: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
