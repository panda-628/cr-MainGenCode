import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    /**
     * Retrieve the list of warehouses.
     * @return A list of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Set the list of warehouses.
     * @param warehouses The list of warehouses to set.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return Total volume of products supplied by the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getOccupations().stream())
                .filter(occupation -> occupation.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Find all warehouse locations (city and address) where a specific product is stored.
     * @param productName The name of the product.
     * @return A list of pairs containing city and address of warehouses storing the product.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.containsProduct(productName))
                .map(warehouse -> new Pair<>(warehouse.getCity(), warehouse.getAddress()))
                .collect(Collectors.toList());
    }
}

/**
 * Represents a warehouse with its details and stored products.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

    /**
     * Retrieve the city of the warehouse.
     * @return The city of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Set the city of the warehouse.
     * @param city The city to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retrieve the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the warehouse.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieve the surface area of the warehouse.
     * @return The surface area in square meters.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Set the surface area of the warehouse.
     * @param surface The surface area in square meters.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Retrieve the list of product occupations in the warehouse.
     * @return A list of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Set the list of product occupations in the warehouse.
     * @param occupations The list of product occupations to set.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieve the names of all toxic products in the warehouse.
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
     * Retrieve the list of unique suppliers whose products are stored in the warehouse.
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
     * Check if the warehouse contains a specific product by name.
     * @param productName The name of the product.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents the relationship between a product and its volume in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Retrieve the volume of the product.
     * @return The volume in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Set the volume of the product.
     * @param volume The volume in cubic meters.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Retrieve the product.
     * @return The product.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Set the product.
     * @param product The product to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with its details.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Retrieve the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the product.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Check if the product is toxic.
     * @return True if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Set whether the product is toxic.
     * @param isToxic True if the product is toxic, false otherwise.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Retrieve the supplier of the product.
     * @return The supplier.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Set the supplier of the product.
     * @param supplier The supplier to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with its details.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Retrieve the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the supplier.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieve the address of the supplier.
     * @return The address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the supplier.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Utility class to represent a pair of values.
 */
 class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:36:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
