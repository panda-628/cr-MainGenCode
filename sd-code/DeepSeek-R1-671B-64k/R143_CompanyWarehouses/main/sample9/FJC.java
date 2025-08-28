import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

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
        return Objects.equals(name, supplier.name) && 
               Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

/**
 * Represents a product stored in warehouses.
 */
 class Product {
    private Supplier supplier;
    private String name;
    private boolean toxic;
    private double volume; // in m³

public Product() {
    }
    public Product(Supplier supplier, String name, boolean toxic, double volume) {
        this.supplier = supplier;
        this.name = name;
        this.toxic = toxic;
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
        return toxic;
    }

    public void setToxic(boolean toxic) {
        this.toxic = toxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

/**
 * Represents a warehouse storing products.
 */
 class Warehouse {
    private String city;
    private String address;
    private double surface; // in m²
    private List<Product> products = new ArrayList<>();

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
     * @param product The product to add
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from this warehouse.
     * @param product The product to remove
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves distinct toxic product names in this warehouse.
     * @return List of distinct toxic product names (empty if none found)
     */
    public List<String> getToxicProductNames() {
        Set<String> toxicNames = new HashSet<>();
        for (Product p : products) {
            if (p.isToxic()) {
                toxicNames.add(p.getName());
            }
        }
        return new ArrayList<>(toxicNames);
    }

    /**
     * Retrieves unique suppliers of products in this warehouse.
     * @return List of unique suppliers (empty if no products)
     */
    public List<Supplier> getUniqueSuppliers() {
        return new ArrayList<>(new HashSet<>(products.stream()
            .map(Product::getSupplier)
            .toList()));
    }

    /**
     * Checks if warehouse contains a product by name.
     * @param productName The product name to search for
     * @return true if product exists, false otherwise
     */
    public boolean containsProductByName(String productName) {
        for (Product p : products) {
            if (p.getName().equals(productName)) {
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
     * @param warehouse The warehouse to add
     */
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Removes a warehouse from the company.
     * @param warehouse The warehouse to remove
     */
    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Retrieves toxic product names from a specific warehouse.
     * @param city City of the warehouse
     * @param address Address of the warehouse
     * @return List of toxic product names (empty if none or warehouse not found)
     */
    public List<String> getToxicProductNamesInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        return warehouse != null ? warehouse.getToxicProductNames() : new ArrayList<>();
    }

    /**
     * Retrieves unique suppliers from a specific warehouse.
     * @param city City of the warehouse
     * @param address Address of the warehouse
     * @return List of unique suppliers (empty if none or warehouse not found)
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String city, String address) {
        Warehouse warehouse = findWarehouse(city, address);
        return warehouse != null ? warehouse.getUniqueSuppliers() : new ArrayList<>();
    }

    /**
     * Calculates total volume of products from a supplier across all warehouses.
     * @param supplierName Name of the supplier
     * @return Total volume (0 if no products found)
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().getName().equals(supplierName)) {
                    totalVolume += p.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Checks if a warehouse contains a specific product.
     * @param city City of the warehouse
     * @param address Address of the warehouse
     * @param productName Product name to search for
     * @return true if found, false if warehouse or product doesn't exist
     */
    public boolean warehouseContainsProduct(String city, String address, String productName) {
        Warehouse warehouse = findWarehouse(city, address);
        return warehouse != null && warehouse.containsProductByName(productName);
    }

    /**
     * Finds locations of a product by name across all warehouses.
     * @param productName Product name to search for
     * @return List of [city, address] pairs (empty if product not found)
     */
    public List<String[]> getProductLocations(String productName) {
        List<String[]> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.containsProductByName(productName)) {
                locations.add(new String[]{w.getCity(), w.getAddress()});
            }
        }
        return locations;
    }

    // Helper method to find warehouse by city and address
    private Warehouse findWarehouse(String city, String address) {
        for (Warehouse w : warehouses) {
            if (w.getCity().equals(city) && w.getAddress().equals(address)) {
                return w;
            }
        }
        return null;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:13:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
