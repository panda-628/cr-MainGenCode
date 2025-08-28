import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a Supplier with a name and address.
 */
class Supplier {
    private String name;
    private String address;

    /**
     * Constructs a Supplier with the specified name and address.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Gets the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name The new name of the supplier.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the address of the supplier.
     * @return The address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address The new address of the supplier.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a Product with a name, toxicity, and supplier.
 */
class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Constructs a Product with the specified name, toxicity, and supplier.
     * @param name The name of the product.
     * @param isToxic Whether the product is toxic.
     * @param supplier The supplier of the product.
     */
    public Product(String name, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.supplier = supplier;
    }

    /**
     * Gets the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name The new name of the product.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the product is toxic.
     * @return true if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets the toxicity status of the product.
     * @param isToxic The new toxicity status of the product.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Gets the supplier of the product.
     * @return The supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier The new supplier of the product.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents the occupation of a product in a warehouse with its volume.
 */
class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Constructs a ProductOccupation with the specified volume and product.
     * @param volume The volume of the product.
     * @param product The product.
     */
    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    /**
     * Gets the volume of the product.
     * @return The volume of the product.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product.
     * @param volume The new volume of the product.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Gets the product.
     * @return The product.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product.
     * @param product The new product.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a Warehouse with a city, address, surface, and list of product occupations.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Constructs a Warehouse with the specified city, address, surface, and product occupations.
     * @param city The city where the warehouse is located.
     * @param address The address of the warehouse.
     * @param surface The surface area of the warehouse.
     * @param occupations The list of product occupations in the warehouse.
     */
    public Warehouse(String city, String address, double surface, List<ProductOccupation> occupations) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = occupations;
    }

    /**
     * Gets the city where the warehouse is located.
     * @return The city where the warehouse is located.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city where the warehouse is located.
     * @param city The new city where the warehouse is located.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address The new address of the warehouse.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the surface area of the warehouse.
     * @return The surface area of the warehouse.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface area of the warehouse.
     * @param surface The new surface area of the warehouse.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Gets the list of product occupations in the warehouse.
     * @return The list of product occupations in the warehouse.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations in the warehouse.
     * @param occupations The new list of product occupations in the warehouse.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves a list of toxic product names present in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the list of unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .map(Product::getSupplier)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Verifies if the warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents a Company with a list of warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    /**
     * Constructs a Company with the specified list of warehouses.
     * @param warehouses The list of warehouses the company has.
     */
    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Gets the list of warehouses the company has.
     * @return The list of warehouses the company has.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses the company has.
     * @param warehouses The new list of warehouses the company has.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .mapToDouble(occupation -> occupation.getVolume() *
                        (occupation.getProduct().getSupplier().getName().equals(supplierName) ? 1 : 0))
                .sum();
    }

    /**
     * Verifies if the company contains a specific product by product name and returns its locations.
     * @param productName The name of the product to check.
     * @return A list of warehouse cities and addresses if found, or an empty list if the product is not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.containsProduct(productName))
                .map(warehouse -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                .collect(Collectors.toList());
    }
}

/**
 * Represents a simple pair of two elements.
 */
class Pair<K, V> {
    private K key;
    private V value;

    /**
     * Constructs a Pair with the specified key and value.
     * @param key The key.
     * @param value The value.
     */
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    /**
     * Gets the key.
     * @return The key.
     */
    public K getKey() {
        return key;
    }

    /**
     * Sets the key.
     * @param key The new key.
     */
    public void setKey(K key) {
        this.key = key;
    }

    /**
     * Gets the value.
     * @return The value.
     */
    public V getValue() {
        return value;
    }

    /**
     * Sets the value.
     * @param value The new value.
     */
    public void setValue(V value) {
        this.value = value;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:04:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
