import java.util.*;

/**
 * Represents a product with its name, toxicity, volume, and supplier.
 */
 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    /**
     * Constructs a Product with the specified name, toxicity, volume, and supplier.
     * @param name The name of the product.
     * @param isToxic Whether the product is toxic.
     * @param volume The volume of the product in cubic meters.
     * @param supplier The supplier of the product.
     */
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
 * Represents a supplier with its name and address and a list of products.
 */
 class Supplier {
    private String name;
    private String address;
    private List<Product> products;

    /**
     * Constructs a Supplier with the specified name, address, and products.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
public Supplier() {
        this.products = new ArrayList<>();
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
        this.products = new ArrayList<>();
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

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}

/**
 * Represents a warehouse with its surface, address, and a list of products.
 */
 class Warehouse {
    private double surface;
    private String address;
    private List<Product> products;

    /**
     * Constructs a Warehouse with the specified surface, address, and products.
     * @param surface The surface of the warehouse in square meters.
     * @param address The address of the warehouse.
     */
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

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }
}

/**
 * Represents a company with its list of warehouses.
 */
 class Company {
    private List<Warehouse> warehouses;

    /**
     * Constructs a Company with an empty list of warehouses.
     */
    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseName The name of the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProducts(String warehouseName) {
        List<String> toxicProducts = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.isToxic()) {
                        toxicProducts.add(product.getName());
                    }
                }
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseName The name of the warehouse.
     * @return A list of unique supplier names.
     */
    public List<String> getUniqueSuppliers(String warehouseName) {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    uniqueSuppliers.add(product.getSupplier().getName());
                }
            }
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier.
     * @param warehouseName The name of the warehouse.
     * @return The total volume of products.
     */
    public double getTotalVolumeBySupplier(String supplierName, String warehouseName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getSupplier().getName().equals(supplierName)) {
                        totalVolume += product.getVolume();
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verifies that a warehouse contains a specific product by product name.
     * @param productName The name of the product.
     * @param warehouseName The name of the warehouse.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName, String warehouseName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().equals(warehouseName)) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getName().equals(productName)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Verifies that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if found, empty list otherwise.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    locations.add(warehouse.getAddress());
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:11:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
