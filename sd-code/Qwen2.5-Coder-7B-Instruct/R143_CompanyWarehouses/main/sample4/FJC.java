import java.util.*;

/**
 * Represents a product with attributes like name, volume, supplier, and toxicity.
 */
 class Product {
    private String name;
    private double volume;
    private Supplier supplier;
    private boolean isToxic;

    /**
     * Constructs a product with the given name, volume, supplier, and toxicity.
     * @param name The name of the product.
     * @param volume The volume of the product in cubic meters.
     * @param supplier The supplier of the product.
     * @param isToxic Whether the product is toxic.
     */
public Product() {
    }
    public Product(String name, double volume, Supplier supplier, boolean isToxic) {
        this.name = name;
        this.volume = volume;
        this.supplier = supplier;
        this.isToxic = isToxic;
    }

    /**
     * Returns the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the volume of the product.
     * @return The volume of the product in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Returns the supplier of the product.
     * @return The supplier of the product.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Sets the supplier of the product.
     * @param supplier The supplier of the product.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    /**
     * Returns whether the product is toxic.
     * @return Whether the product is toxic.
     */
    public boolean isToxic() {
        return isToxic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Double.compare(product.volume, volume) == 0 && isToxic == product.isToxic && Objects.equals(name, product.name) && Objects.equals(supplier, product.supplier);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, volume, supplier, isToxic);
    }
}

/**
 * Represents a supplier with attributes like name and address.
 */
 class Supplier {
    private String name;
    private String address;
    private Set<Product> products = new HashSet<>();

    /**
     * Constructs a supplier with the given name and address.
     * @param name The name of the supplier.
     * @param address The address of the supplier.
     */
public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    /**
     * Returns the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the address of the supplier.
     * @return The address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Returns a set of products supplied by the supplier.
     * @return A set of products supplied by the supplier.
     */
    public Set<Product> getProducts() {
        return products;
    }

    /**
     * Adds a product to the supplier.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
        product.setSupplier(this);
    }

    /**
     * Removes a product from the supplier.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
        product.setSupplier(null);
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
 * Represents a warehouse with attributes like address, surface, and a collection of products.
 */
 class Warehouse {
    private String address;
    private double surface;
    private Set<Product> products = new HashSet<>();

    /**
     * Constructs a warehouse with the given address and surface.
     * @param address The address of the warehouse.
     * @param surface The surface of the warehouse in square meters.
     */
public Warehouse() {
    }
    public Warehouse(String address, double surface) {
        this.address = address;
        this.surface = surface;
    }

    /**
     * Returns the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Returns the surface of the warehouse.
     * @return The surface of the warehouse in square meters.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Returns a set of products in the warehouse.
     * @return A set of products in the warehouse.
     */
    public Set<Product> getProducts() {
        return products;
    }

    /**
     * Adds a product to the warehouse.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Verifies if a product is in the warehouse by product name.
     * @param name The name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String name) {
        for (Product product : products) {
            if (product.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a list of warehouse cities and addresses where the product is stored.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses where the product is stored.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                locations.add(getAddress());
            }
        }
        return locations;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Warehouse warehouse = (Warehouse) o;
        return Double.compare(warehouse.surface, surface) == 0 && Objects.equals(address, warehouse.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, surface);
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:16:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
