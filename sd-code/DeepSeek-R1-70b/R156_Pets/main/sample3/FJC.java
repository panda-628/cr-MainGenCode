import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can have multiple pets.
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
     * Adds a pet to the house if it doesn't belong to any other house.
     * 
     * @param pet The pet to add.
     * @return true if the pet was added successfully, false otherwise.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        if (pet.getHouse() != null) {
            return false;
        }
        if (this.pets.contains(pet)) {
            return false;
        }
        this.pets.add(pet);
        pet.setHouse(this);
        return true;
    }

    /**
     * Removes a specified pet from the house.
     * 
     * @param pet The pet to remove.
     * @return true if the pet was removed, false otherwise.
     */
    public boolean removePet(Pet pet) {
        if (pet == null || pet.getHouse() != this) {
            return false;
        }
        boolean removed = this.pets.remove(pet);
        if (removed) {
            pet.setHouse(null);
        }
        return removed;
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
     * Retrieves a list of pets of a specific type (dog or cat) in the house.
     * 
     * @param type The type of pet, either "dog" or "cat".
     * @return A list of pets of the specified type, empty if none.
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets) {
            if (type.equals("dog") && pet instanceof Dog) {
                result.add(pet);
            } else if (type.equals("cat") && pet instanceof Cat) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts the number of pets in the house.
     * 
     * @return The number of pets, 0 if there are none.
     */
    public int countPets() {
        return this.pets.size();
    }
}

/**
 * Abstract class representing a pet with a name and a house.
 */
abstract class Pet {
    protected String name;
    protected House house;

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

    public abstract String makeNoise();

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Pet)) {
            return false;
        }
        Pet other = (Pet) obj;
        return this.name.equals(other.name) && this.getClass().equals(other.getClass());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, getClass());
    }
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {

public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeNoise() {
        return "bark";
    }
}

/**
 * Represents a cat, a type of pet.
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
/*
 * === COMPILE LOG ===
 * 2025-06-29 21:14:59
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
