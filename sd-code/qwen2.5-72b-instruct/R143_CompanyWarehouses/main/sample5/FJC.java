import java.util.*;

/**
 * Represents a supplier of products.
 */
class Supplier {
    private String name;
    private String address;

public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return Objects.equals(name, supplier.name) && Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

/**
 * Represents a product stored in a warehouse.
 */
class Product {
    private String name;
    private Supplier supplier;
    private boolean isToxic;
    private double volume; // in cubic meters

public Product() {
    }
    public Product(String name, Supplier supplier, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setToxic(boolean toxic) {
        isToxic = toxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

/**
 * Represents a warehouse where products are stored.
 */
class Warehouse {
    private String address;
    private double surfaceArea; // in square meters
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        if (!products.contains(product)) {
            products.add(product);
        }
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }
}

/**
 * Represents a company with multiple warehouses.
 */
class Company {
    private Map<String, Warehouse> warehouses;

    public Company() {
        this.warehouses = new HashMap<>();
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.put(warehouse.getAddress(), warehouse);
    }

    /**
     * Retrieves a warehouse by its address.
     * @param address The address of the warehouse.
     * @return The warehouse if found, otherwise null.
     */
    public Warehouse getWarehouse(String address) {
        return warehouses.get(address);
    }

    /**
     * Retrieves a list of all toxic product names in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of toxic product names, or an empty list if none exist or the warehouse does not exist.
     */
    public List<String> getToxicProductsInWarehouse(String warehouseAddress) {
        Warehouse warehouse = warehouses.get(warehouseAddress);
        if (warehouse == null) {
            return Collections.emptyList();
        }
        return warehouse.getProducts().stream()
                .filter(Product::isToxic)
                .map(Product::getName)
                .toList();
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of unique suppliers, or an empty list if no products exist or the warehouse does not exist.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String warehouseAddress) {
        Warehouse warehouse = warehouses.get(warehouseAddress);
        if (warehouse == null) {
            return Collections.emptyList();
        }
        return warehouse.getProducts().stream()
                .map(Product::getSupplier)
                .distinct()
                .toList();
    }

    /**
     * Counts the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if none exist.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.values().stream()
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verifies if a specific product exists in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @param productName The name of the product.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean verifyProductInWarehouse(String warehouseAddress, String productName) {
        Warehouse warehouse = warehouses.get(warehouseAddress);
        if (warehouse == null) {
            return false;
        }
        return warehouse.getProducts().stream()
                .anyMatch(product -> product.getName().equals(productName));
    }

    /**
     * Finds the locations of a specific product across all warehouses.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is found, or an empty list if not found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.entrySet().stream()
                .filter(entry -> entry.getValue().getProducts().stream()
                        .anyMatch(product -> product.getName().equals(productName)))
                .map(entry -> "City: " + entry.getKey() + ", Address: " + entry.getValue().getAddress())
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:49:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
