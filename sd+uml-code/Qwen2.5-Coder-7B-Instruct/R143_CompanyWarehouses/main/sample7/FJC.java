import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents a Company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Gets the list of warehouses.
     * @return The list of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses.
     * @param warehouses The list of warehouses to set.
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
                .filter(occupation -> occupation.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Finds the locations of a specific product by product name.
     * @param productName The name of the product.
     * @return A list of locations (city and address) where the product is found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.containsProduct(productName))
                .map(warehouse -> warehouse.getCity() + ": " + warehouse.getAddress())
                .collect(Collectors.toList());
    }
}

/**
 * Represents a Warehouse with products and their occupancies.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Gets the city of the warehouse.
     * @return The city of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city of the warehouse.
     * @param city The city to set.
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
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the surface of the warehouse.
     * @return The surface of the warehouse.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface of the warehouse.
     * @param surface The surface to set.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Gets the list of product occupations.
     * @return The list of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations.
     * @param occupations The list of product occupations to set.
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
                .filter(occupation -> occupation.getProduct().isToxic())
                .map(occupation -> occupation.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return new ArrayList<>(occupations.stream()
                .map(occupation -> occupation.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList()));
    }

    /**
     * Verifies that the warehouse contains a specific product by product name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents an occupation of a product in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Gets the volume of the product occupation.
     * @return The volume of the product occupation.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume The volume to set.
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
     * @param product The product to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with its supplier, name, and toxicity.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Gets the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the product is toxic.
     * @return True if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets the toxicity of the product.
     * @param isToxic The toxicity to set.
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
     * @param supplier The supplier to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with a name and address.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Gets the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name The name to set.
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
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:01:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
