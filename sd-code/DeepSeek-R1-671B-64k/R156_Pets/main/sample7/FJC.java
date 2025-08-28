import java.util.ArrayList;
import java.util.List;

/**
 * Represents a house that can contain pets (dogs or cats).
 * Manages bidirectional relationships between house and pets.
 */
class House {
    private List<Pet> pets = new ArrayList<>();

    /**
     * Retrieves names of all pets (dogs and cats) in this house.
     * 
     * @return List of pet names, or null if no pets exist.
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
     * @param pet Pet to be added
     * @return true if added successfully, false if pet already has a house
     */
    public boolean addPet(Pet pet) {
        if (pet == null || pet.getHouse() != null) {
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
     * Removes a pet from this house if it currently belongs here.
     * 
     * @param pet Pet to be removed
     * @return true if removed successfully, false if pet doesn't belong here
     */
    public boolean removePet(Pet pet) {
        if (pet == null || pet.getHouse() != this) {
            return false;
        }
        pets.remove(pet);
        pet.setHouse(null);
        return true;
    }

    /**
     * Retrieves pets of specific type (dog/cat) in this house.
     * 
     * @param type "dog" or "cat" (case-insensitive)
     * @return List of matching pets, empty list if none found
     */
    public List<Pet> getPetsByType(String type) {
        List<Pet> result = new ArrayList<>();
        if (type == null)
            return result;

        String normalizedType = type.trim().toLowerCase();
        for (Pet pet : pets) {
            if (("dog".equals(normalizedType) && pet instanceof Dog) ||
                    ("cat".equals(normalizedType) && pet instanceof Cat)) {
                result.add(pet);
            }
        }
        return result;
    }

    /**
     * Counts pets in this house.
     * 
     * @return Number of pets (0 if empty)
     */
    public int countPets() {
        return pets.size();
    }

    // Getters and setters
    public List<Pet> getPets() {
        return new ArrayList<>(pets); // Return copy to preserve encapsulation
    }

    public void setPets(List<Pet> pets) {
        // Clear existing relationships
        for (Pet p : new ArrayList<>(this.pets)) {
            removePet(p);
        }
        // Add new pets
        for (Pet p : pets) {
            addPet(p);
        }
    }
}

/**
 * Abstract base class for pets with name and house relationship.
 */
abstract class Pet {
    private String name;
    private House house; // Back-reference to owning house

    /**
     * Creates pet with specified name.
     * 
     * @param name Pet's name
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Command for pet to make characteristic noise.
     * 
     * @return Noise string representation
     */
    public abstract String makeNoise();

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public House getHouse() {
        return house;
    }

    /**
     * Sets house reference (package-private for bidirectional control).
     * 
     * @param house Owning house instance
     */
    void setHouse(House house) {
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

    @Override
    public String makeNoise() {
        return "Woof!";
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

    @Override
    public String makeNoise() {
        return "Meow!";
    }
}
/*
 * === COMPILE LOG ===
 * 2025-07-01 17:44:45
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
