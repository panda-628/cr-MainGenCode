import java.util.*;

/**
 * Represents a Supplier with a name and address.
 */
class Supplier {
    private String name;
    private String address;

    // Constructor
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

    // Override equals and hashCode for Set operations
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
 * Represents a Product with a name, toxicity, volume, and supplier.
 */
class Product {
    private String name;
    private boolean isToxic;
    private double volume; // in m^3
    private Supplier supplier;

    // Constructor
public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a Warehouse with a surface area, address, and list of products.
 */
class Warehouse {
    private double surface; // in m²
    private String address;
    private List<Product> products;

    // Constructor
public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
        this.products = new ArrayList<>();
    }

    // Getters and Setters
    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    /**
     * Add a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Remove a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }
}

/**
 * Represents a Company with multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    // Constructor
    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Retrieve a list of all toxic product names in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of toxic product names, or an empty list if none are found.
     */
    public List<String> getToxicProductNames(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .filter(Product::isToxic)
                .map(Product::getName)
                .toList();
    }

    /**
     * Retrieve the list of all unique suppliers in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @return A list of unique suppliers, or an empty list if none are found.
     */
    public Set<Supplier> getUniqueSuppliers(String warehouseAddress) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .map(Product::getSupplier)
                .collect(Collectors.toSet());
    }

    /**
     * Count the total volume of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier, or 0 if none are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getProducts().stream())
                .filter(p -> p.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }

    /**
     * Verify if a specific product exists in a specific warehouse.
     * @param warehouseAddress The address of the warehouse.
     * @param productName The name of the product.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean verifyProductInWarehouse(String warehouseAddress, String productName) {
        return warehouses.stream()
                .filter(w -> w.getAddress().equals(warehouseAddress))
                .flatMap(w -> w.getProducts().stream())
                .anyMatch(p -> p.getName().equals(productName));
    }

    /**
     * Find the locations of a specific product across all warehouses.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses, or an empty list if the product is not found.
     */
    public List<String> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.getProducts().stream().anyMatch(p -> p.getName().equals(productName)))
                .map(w -> "City: " + w.getAddress().split(",")[0] + ", Address: " + w.getAddress())
                .toList();
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:37:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_081641_qwen2.5-72b-instruct\R143_CompanyWarehouses_sample2\src\FJC.java:200: 错误: 找不到符号
                .collect(Collectors.toSet());
                         ^
  符号:   变量 Collectors
  位置: 类 Company
1 个错误
=== END COMPILE LOG ===*/
