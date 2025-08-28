import java.util.*;

/**
 * Represents a product stored in a warehouse.
 */
class Product {
    private String name;
    private boolean isToxic;
    private double volume; // in cubic meters
    private Supplier supplier;

    /**
     * Constructor for Product.
     * @param name The name of the product.
     * @param isToxic Whether the product is toxic.
     * @param volume The volume occupied by the product (m^3).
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
 * Represents a supplier of products.
 */
class Supplier {
    private String name;
    private String address;

    /**
     * Constructor for Supplier.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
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
}

/**
 * Represents a warehouse where products are stored.
 */
class Warehouse {
    private String address;
    private double surface; // in square meters
    private List<Product> products;

    /**
     * Constructor for Warehouse.
     * @param address The address of the warehouse.
     * @param surface The surface area of the warehouse (m²).
     */
public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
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

    /**
     * Retrieves a list of all toxic product names in the warehouse.
     * @return A list of toxic product names. Returns an empty list if no toxic products are found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique supplier names. Returns an empty list if no products are stored.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Checks if the warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product is found, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a company with multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    /**
     * Constructor for Company.
     */
    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return Collections.unmodifiableList(warehouses);
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        if (!warehouses.contains(warehouse)) {
            warehouses.add(warehouse);
        }
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove.
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name across all warehouses.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier. Returns 0 if no products are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all locations (cities and addresses) where a specific product exists.
     * @param productName The name of the product to search for.
     * @return A list of warehouse addresses where the product is found. Returns an empty list if the product is not found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 09:59:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
