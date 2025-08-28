import java.util.*;

/**
 * Represents a Product in a warehouse.
 */
class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    /**
     * Constructs a new Product.
     * @param name The name of the product.
     * @param isToxic Indicates if the product is toxic.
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
        supplier.addProduct(this);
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
        supplier.addProduct(this);
    }
}

/**
 * Represents a Supplier of products.
 */
class Supplier {
    private String name;
    private String address;
    private List<Product> products = new ArrayList<>();

    /**
     * Constructs a new Supplier.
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
 * Represents a Warehouse that stores products.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products = new ArrayList<>();

    /**
     * Constructs a new Warehouse.
     * @param city The city where the warehouse is located.
     * @param address The address of the warehouse.
     * @param surface The surface of the warehouse in square meters.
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

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves a list of all toxic product names present in the warehouse.
     * @param warehouse The warehouse to check.
     * @return A list of toxic product names.
     */
    public static List<String> getToxicProductNames(Warehouse warehouse) {
        if (warehouse == null || warehouse.getProducts() == null) {
            return Collections.emptyList();
        }
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : warehouse.getProducts()) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in the warehouse.
     * @param warehouse The warehouse to check.
     * @return A list of unique supplier names.
     */
    public static List<String> getUniqueSuppliers(Warehouse warehouse) {
        if (warehouse == null || warehouse.getProducts() == null) {
            return Collections.emptyList();
        }
        Set<String> supplierNames = new HashSet<>();
        for (Product product : warehouse.getProducts()) {
            supplierNames.add(product.getSupplier().getName());
        }
        return new ArrayList<>(supplierNames);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific warehouse.
     * @param warehouse The warehouse to check.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier.
     */
    public static double getTotalVolumeBySupplier(Warehouse warehouse, String supplierName) {
        if (warehouse == null || warehouse.getProducts() == null) {
            return 0;
        }
        double totalVolume = 0;
        for (Product product : warehouse.getProducts()) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify that a warehouse contains a specific product by product name.
     * @param warehouse The warehouse to check.
     * @param productName The name of the product.
     * @return true if the product is in the warehouse; false otherwise.
     */
    public static boolean containsProduct(Warehouse warehouse, String productName) {
        if (warehouse == null || warehouse.getProducts() == null) {
            return false;
        }
        for (Product product : warehouse.getProducts()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param warehouses The list of warehouses to check.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is stored.
     */
    public static List<String> findProductLocations(List<Warehouse> warehouses, String productName) {
        if (warehouses == null) {
            return Collections.emptyList();
        }
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (containsProduct(warehouse, productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:14:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
