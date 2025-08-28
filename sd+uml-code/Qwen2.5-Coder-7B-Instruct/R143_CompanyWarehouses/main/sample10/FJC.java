import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieves the list of warehouses.
     * @return List of warehouses.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Sets the list of warehouses.
     * @param warehouses List of warehouses to set.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName Name of the supplier.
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
     * Verifies that a warehouse contains a specific product by product name.
     * @param warehouseName Name of the warehouse.
     * @param productName Name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String warehouseName, String productName) {
        return warehouses.stream()
                .filter(warehouse -> warehouse.getCity().equals(warehouseName))
                .anyMatch(warehouse -> warehouse.containsProduct(productName));
    }

    /**
     * Verifies that the company contains a specific product by product name and returns its locations.
     * @param productName Name of the product.
     * @return List of warehouse cities and addresses if found, empty list if the product is not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse with its products and properties.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    /**
     * Retrieves the city of the warehouse.
     * @return City of the warehouse.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city of the warehouse.
     * @param city City of the warehouse to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retrieves the address of the warehouse.
     * @return Address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the warehouse.
     * @param address Address of the warehouse to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieves the surface of the warehouse.
     * @return Surface of the warehouse.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Sets the surface of the warehouse.
     * @param surface Surface of the warehouse to set.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Retrieves the list of product occupations.
     * @return List of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Sets the list of product occupations.
     * @param occupations List of product occupations to set.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieves the list of toxic product names in the warehouse.
     * @return List of toxic product names.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(occupation -> occupation.getProduct().isToxic())
                .map(occupation -> occupation.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the list of unique suppliers in the warehouse.
     * @return List of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(occupation -> occupation.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Verifies that the warehouse contains a specific product by product name.
     * @param productName Name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(occupation -> occupation.getProduct().getName().equals(productName));
    }
}

/**
 * Represents the occupation of a product in a warehouse.
 */
 class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Retrieves the volume of the product occupation.
     * @return Volume of the product occupation.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Sets the volume of the product occupation.
     * @param volume Volume of the product occupation to set.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Retrieves the product.
     * @return Product.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product.
     * @param product Product to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

/**
 * Represents a product with its properties.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Retrieves the name of the product.
     * @return Name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the product.
     * @param name Name of the product to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves whether the product is toxic.
     * @return True if the product is toxic, false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Sets whether the product is toxic.
     * @param isToxic True if the product is toxic, false otherwise to set.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Retrieves the supplier of the product.
     * @return Supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier Supplier of the product to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a supplier with its properties.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Retrieves the name of the supplier.
     * @return Name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the supplier.
     * @param name Name of the supplier to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the address of the supplier.
     * @return Address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address of the supplier.
     * @param address Address of the supplier to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }
}

/**
 * Represents a pair of values.
 */
 class Pair<T1, T2> {
    private T1 first;
    private T2 second;

    /**
     * Constructs a new pair.
     * @param first First value.
     * @param second Second value.
     */
    public Pair(T1 first, T2 second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Retrieves the first value.
     * @return First value.
     */
    public T1 getFirst() {
        return first;
    }

    /**
     * Retrieves the second value.
     * @return Second value.
     */
    public T2 getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:03:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
