import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a supplier with a name and address.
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
 * Represents a product stored in a warehouse.
 */
class Product {
    private String name;
    private boolean toxic;
    private double volume; // in cubic meters
    private Supplier supplier;

public Product() {
    }
    public Product(String name, boolean toxic, double volume, Supplier supplier) {
        this.name = name;
        this.toxic = toxic;
        this.volume = volume;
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

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

/**
 * Represents a warehouse that stores products.
 */
class Warehouse {
    private double surface; // in square meters
    private String address;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
        this.products = new ArrayList<>();
    }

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

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return a list of toxic product names, or an empty list if none found.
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
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
     * @return a list of unique suppliers, or an empty list if none found.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Count the total volume of products supplied by a specific supplier name in this warehouse.
     * @param supplierName the name of the supplier to check.
     * @return the total volume of products supplied by the specified supplier, or 0 if none found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verify if this warehouse contains a specific product by product name.
     * @param productName the name of the product to check.
     * @return true if the product exists in the warehouse, false otherwise.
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
 * Represents a company that manages multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    /**
     * Verify if the company contains a specific product by product name and return its locations.
     * @param productName the name of the product to check.
     * @return a list of warehouse addresses containing the product, or an empty list if none found.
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
2025-06-30 10:07:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
