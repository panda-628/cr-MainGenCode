import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a supplier of products.
 */
 class Supplier {
    private String name;
    private String address;

    /**
     * Constructs a Supplier with specified name and address.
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
 * Represents a product with supplier, name, toxicity, and volume.
 */
 class Product {
    private Supplier supplier;
    private String name;
    private boolean isToxic;
    private double volume;

    /**
     * Constructs a Product with specified attributes.
     * @param supplier The supplier of the product.
     * @param name The name of the product.
     * @param isToxic Indicates if the product is toxic.
     * @param volume The volume occupied by the product in cubic meters.
     */
public Product() {
    }
    public Product(Supplier supplier, String name, boolean isToxic, double volume) {
        this.supplier = supplier;
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    // Getters and Setters
    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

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
}

/**
 * Represents a warehouse with location, surface area, and stored products.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products = new ArrayList<>();

    /**
     * Constructs a Warehouse with specified attributes.
     * @param city The city where the warehouse is located.
     * @param address The address of the warehouse.
     * @param surface The surface area of the warehouse in square meters.
     */
public Warehouse() {
    }
    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
    }

    // Getters and Setters
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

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
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    /**
     * Adds a product to this warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from this warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves toxic product names in this warehouse.
     * @return List of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return toxicNames;
    }

    /**
     * Retrieves unique suppliers of products in this warehouse.
     * @return Set of unique suppliers.
     */
    public Set<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (Product product : products) {
            suppliers.add(product.getSupplier());
        }
        return suppliers;
    }

    /**
     * Checks if a specific product exists in this warehouse by name.
     * @param productName The name of the product to check.
     * @return true if the product exists, false otherwise.
     */
    public boolean containsProductByName(String productName) {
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
    private List<Warehouse> warehouses = new ArrayList<>();

    // Getters and Setters
public Company() {
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Adds a warehouse to the company.
     * @param warehouse The warehouse to add.
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove.
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Finds a warehouse by city and address.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @return The warehouse or null if not found.
     */
    private Warehouse findWarehouse(String city, String address) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return warehouse;
            }
        }
        return null;
    }

    /**
     * Retrieves toxic product names in a specific warehouse.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @return List of toxic product names, or empty list if warehouse doesn't exist or has no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        return warehouse.getToxicProductNames();
    }

    /**
     * Retrieves unique suppliers in a specific warehouse.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @return List of unique suppliers, or empty list if warehouse doesn't exist or has no products.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(warehouse.getUniqueSuppliers());
    }

    /**
     * Counts total volume of products from a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return Total volume of products from the supplier.
     */
    public double countTotalVolumeBySupplierName(String supplierName) {
        double totalVolume = 0.0;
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
     * Verifies if a specific warehouse contains a product by name.
     * @param city The city of the warehouse.
     * @param address The address of the warehouse.
     * @param productName The name of the product.
     * @return true if product exists in the warehouse, false if warehouse or product doesn't exist.
     */
    public boolean verifyProductInWarehouse(String city, String address, String productName) {
        Warehouse warehouse = findWarehouse(city, address);
        if (warehouse == null) {
            return false;
        }
        return warehouse.containsProductByName(productName);
    }

    /**
     * Finds locations (city and address) of warehouses containing a specific product.
     * @param productName The name of the product to locate.
     * @return List of locations (formatted as "city, address") where the product is found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProductByName(productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:06:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
