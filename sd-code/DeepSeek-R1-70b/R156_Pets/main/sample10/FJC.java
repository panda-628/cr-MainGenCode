import java.util.ArrayList;
import java.util.List;

/**
 * Represents a pet that can be either a dog or a cat.
 */
class Pet {
    private String name;
    private House house;
    private Type type;

    /**
     * Enum representing the type of pet.
     */
    enum Type {
        DOG,
        CAT
    }

    /**
     * Constructs a new Pet with the given name and type.
     * 
     * @param name The name of the pet.
     * @param type The type of the pet (DOG or CAT).
     */
public Pet() {
        this.house = null;
    }
    public Pet(String name, Type type) {
        this.name = name;
        this.type = type;
        this.house = null;
    }

    /**
     * Gets the name of the pet.
     * 
     * @return The pet's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the pet.
     * 
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the type of the pet.
     * 
     * @return The pet's type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets the type of the pet.
     * 
     * @param type The new type.
     */
    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Gets the house where the pet resides.
     * 
     * @return The house instance, or null if the pet has no house.
     */
    public House getHouse() {
        return house;
    }

    /**
     * Sets the house where the pet resides.
     * 
     * @param house The new house instance.
     */
    public void setHouse(House house) {
        this.house = house;
    }

    /**
     * Makes the pet produce its characteristic noise.
     * 
     * @return The noise sound as a string.
     */
    public String makeNoise() {
        if (type == Type.DOG) {
            return "Woof";
        } else {
            return "Meow";
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pet pet = (Pet) obj;
        return Objects.equals(name, pet.name) && type == pet.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

/**
 * Represents a house that can contain multiple pets.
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
     * Retrieves a list of all pet names in the house.
     * 
     * @return A list of pet names, or null if there are no pets.
     */
    public List<String> getAllPetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names.isEmpty() ? null : names;
    }

    /**
     * Adds a pet to the house if it doesn't already belong to another house.
     * 
     * @param pet The pet to be added.
     * @return true if the pet was successfully added; false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pets.contains(pet)) {
            return false;
        }
        if (pet.getHouse() != null) {
            return false;
        }
        pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to be removed.
     * @return true if the pet was successfully removed; false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pets.remove(pet)) {
            pet.setHouse(null);
            return true;
        }
        return false;
    }

    /**
     * Retrieves a list of pets of a specific type in the house.
     * 
     * @param type The type of pets to retrieve (e.g., "DOG" or "CAT").
     * @return A list of pets of the specified type; empty list if none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        try {
            Pet.Type targetType = Pet.Type.valueOf(type.toUpperCase());
            for (Pet pet : pets) {
                if (pet.getType() == targetType) {
                    result.add(pet);
                }
            }
        } catch (IllegalArgumentException e) {
            // Invalid type, return empty list
        }
        return result;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, or 0 if there are none.
     */
    public int countPets() {
        return pets.size();
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 20:58:32
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample10\src\FJC.java:100: 错误: 找不到符号
 * return Objects.equals(name, pet.name) && type == pet.type;
 * ^
 * 符号: 变量 Objects
 * 位置: 类 Pet
 * D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-
 * DeepSeek-R1-70b\R156_Pets_sample10\src\FJC.java:105: 错误: 找不到符号
 * return Objects.hash(name, type);
 * ^
 * 符号: 变量 Objects
 * 位置: 类 Pet
 * 2 个错误
 * === END COMPILE LOG ===
 */
