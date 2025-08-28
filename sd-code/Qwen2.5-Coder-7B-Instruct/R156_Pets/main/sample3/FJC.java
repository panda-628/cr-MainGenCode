/**
 * Represents a pet that can live in a house.
 */
abstract class Pet {
    private String name;

    /**
     * Constructor to initialize the pet with a name.
     * @param name The name of the pet.
     */
public Pet() {
    }
    public Pet(String name) {
        this.name = name;
    }

    /**
     * Getter method for the name of the pet.
     * @return The name of the pet.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter method for the name of the pet.
     * @param name The new name of the pet.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Makes the pet make a noise.
     * @return A string representing the pet's noise.
     */
    public abstract String makeNoise();
}

/**
 * Represents a dog, a type of pet.
 */
class Dog extends Pet {
    /**
     * Constructor to initialize the dog with a name.
     * @param name The name of the dog.
     */
public Dog() {
    }
    public Dog(String name) {
        super(name);
    }

    /**
     * Makes the dog make a noise.
     * @return A string representing the dog's noise.
     */
    @Override
    public String makeNoise() {
        return "Woof!";
    }
}

/**
 * Represents a cat, a type of pet.
 */
class Cat extends Pet {
    /**
     * Constructor to initialize the cat with a name.
     * @param name The name of the cat.
     */
public Cat() {
    }
    public Cat(String name) {
        super(name);
    }

    /**
     * Makes the cat make a noise.
     * @return A string representing the cat's noise.
     */
    @Override
    public String makeNoise() {
        return "Meow!";
    }
}

/**
 * Represents a house that can have pets.
 */
class House {
    private List<Pet> pets;

    /**
     * Constructor to initialize the house with no pets.
     */
    public House() {
        this.pets = new ArrayList<>();
    }

    /**
     * Retrieves a list of all pet names (dogs and cats) living in the house.
     * @return A list of pet names or null if there are no pets.
     */
    public List<String> getAllPetNames() {
        if (pets.isEmpty()) {
            return null;
        }
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
    }

    /**
     * Adds a pet to the house.
     * @param pet The pet to add to the house.
     * @return true if the pet is added successfully, false if the pet already belongs to any house.
     */
    public boolean addPet(Pet pet) {
        if (pet == null) {
            return false;
        }
        for (Pet p : pets) {
            if (p.getName().equals(pet.getName())) {
                return false;
            }
        }
        pets.add(pet);
        return true;
    }

    /**
     * Removes a specified pet from its current house.
     * @param pet The pet to remove from the house.
     * @return true if the pet is removed successfully, false if the pet does not belong to the given house.
     */
    public boolean removePet(Pet pet) {
        if (pet == null) {
            return false;
        }
        return pets.remove(pet);
    }

    /**
     * Retrieves a list of pets of a specific type (dog or cat) that live in a particular house.
     * @param petType The type of pet to retrieve (either "dog" or "cat").
     * @return A list of pets of the specified type or an empty list if there are no pets of that type.
     */
    public List<Pet> getPetsByType(String petType) {
        if ("dog".equalsIgnoreCase(petType)) {
            return pets.stream().filter(p -> p instanceof Dog).collect(Collectors.toList());
        } else if ("cat".equalsIgnoreCase(petType)) {
            return pets.stream().filter(p -> p instanceof Cat).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    /**
     * Counts the number of pets in a particular house.
     * @return The number of pets in the house or 0 if there are no pets.
     */
    public int countPets() {
        return pets.size();
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:28:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:86: 错误: 找不到符号
    private List<Pet> pets;
            ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:99: 错误: 找不到符号
    public List<String> getAllPetNames() {
           ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:141: 错误: 找不到符号
    public List<Pet> getPetsByType(String petType) {
           ^
  符号:   类 List
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:92: 错误: 找不到符号
        this.pets = new ArrayList<>();
                        ^
  符号:   类 ArrayList
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:103: 错误: 找不到符号
        return pets.stream().map(Pet::getName).collect(Collectors.toList());
                                                       ^
  符号:   变量 Collectors
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:143: 错误: 找不到符号
            return pets.stream().filter(p -> p instanceof Dog).collect(Collectors.toList());
                                                                       ^
  符号:   变量 Collectors
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:145: 错误: 找不到符号
            return pets.stream().filter(p -> p instanceof Cat).collect(Collectors.toList());
                                                                       ^
  符号:   变量 Collectors
  位置: 类 House
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R156_Pets_sample3\src\FJC.java:147: 错误: 找不到符号
        return new ArrayList<>();
                   ^
  符号:   类 ArrayList
  位置: 类 House
8 个错误
=== END COMPILE LOG ===*/
