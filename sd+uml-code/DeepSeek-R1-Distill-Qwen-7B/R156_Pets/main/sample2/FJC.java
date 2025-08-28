import java.util.ArrayList;
import java.util.List;

class House {
    private List<Pet> pets;

    public House() {
        this.pets = new ArrayList<>();
    }

    public List<String> retrievePetNames() {
        List<String> names = new ArrayList<>();
        for (Pet pet : pets) {
            names.add(pet.getName());
        }
        return names;
    }

    public boolean addPet(Pet pet) {
        if (pet.getHouse() != null) {
            return false;
        }
        if (pet.getName() == null) {
            return false;
        }
        pet.setHouse(this);
        this.pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        if (pet.getHouse() != this) {
            return false;
        }
        for (int i = this.pets.size() - 1; i >= 0; i--) {
            Pet currentPet = this.pets.get(i);
            if (currentPet == pet) {
                this.pets.remove(i);
                pet.setHouse(null);
                return true;
            }
        }
        return false;
    }

    public List<Pet> getPetsByType(String type) {
        List<Pet> pets = new ArrayList<>();
        for (Pet pet : this.pets) {
            if (pet.getClass() == Dog.class && type.equals("dog")) {
                pets.add(pet);
            } else if (pet.getClass() == Cat.class && type.equals("cat")) {
                pets.add(pet);
            }
        }
        return pets;
    }

    public int getPetCount() {
        return this.pets.size();
    }
}

class Pet {
    private House house;
    private String name;

    public Pet(String name) {
        this.name = name;
        this.house = null;
    }

    public House getHouse() {
        return house;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public void makeNoise() {
        System.out.println("The " + getName() + " makes noise.");
    }
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }
}
/*
 * === COMPILE LOG ===
 * 2025-06-29 03:22:27
 * Compilation SUCCEEDED
 * === END COMPILE LOG ===
 */
