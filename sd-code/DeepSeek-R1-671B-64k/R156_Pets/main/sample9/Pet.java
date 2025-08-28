import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a house that can contain pets (dogs and cats).
 * Maintains bidirectional relationships with pets and provides
 * methods to manage pets in the house.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves all pet names (both dogs and cats) living in this house.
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
     * @return true if added successfully, false if pet already belongs to a house
     */
    public boolean addPet(Pet pet) {
        Objects.requireNonNull(pet, "Pet cannot be null");
        if (pet.getHouse() != null) {
            return false; // Pet already belongs to a house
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
     * @return true if removed successfully, false if pet doesn't belong to this
     *         house
     */
    public boolean removePet(Pet pet) {
        Objects.requireNonNull(pet, "Pet cannot be null");
        if (pet.getHouse() != this) {
            return false; // Pet doesn't belong to this house
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves pets of a specific type (dog or cat) living in this house.
     * 
     * @param type The type of pet ("dog" or "cat")
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(String type) {
        Objects.requireNonNull(type, "Type cannot be null");
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equalsIgnoreCase(pet.getType())) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in this house.
     * 
     * @return Number of pets, 0 if no pets
     */
    public int countPets() {
        return pets.size();
    }

    // Generated getters and setters
    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}

/**
 * Abstract base class representing a pet.
 */
public abstract class Pet {
    private String name;
    private House house;

    /**
     * Creates a pet with the specified name.
     * 
     * @param name Name of the pet
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Produces the characteristic noise of the pet.
     * 
     * @return String representing the noise
     */
    public abstract String makeNoise();

    /**
     * Gets the type of pet (dog/cat).
     * 
     * @return Type as a string
     */
    public abstract String getType();

    // Generated getters and setters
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
}

/**
 * Represents a dog pet.
 */
class Dog extends Pet {
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * {@inheritDoc}
     * 
     * @return "Woof"
     */
    @Override
    public String makeNoise() {
        return "Woof";
    }

    /**
     * {@inheritDoc}
     * 
     * @return "dog"
     */
    @Override
    public String getType() {
        return "dog";
    }
}

/**
 * Represents a cat pet.
 */
class Cat extends Pet {
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * {@inheritDoc}
     * 
     * @return "Meow"
     */
    @Override
    public String makeNoise() {
        return "Meow";
    }

    /**
     * {@inheritDoc}
     * 
     * @return "cat"
     */
    @Override
    public String getType() {
        return "cat";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:22:08
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_160532_DMXAPI-HuoShan
 * -DeepSeek-R1-671B-64k\R156_Pets_sample9\src\FJC.java:95: 错误: 类 Pet 是公共的, 应在名为
 * Pet.java 的文件中声明
 * public abstract class Pet {
 * ^
 * 1 个错误
 * === END COMPILE LOG ===
 */
