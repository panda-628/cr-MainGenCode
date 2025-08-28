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
    private boolean isToxic;
    private double volume; // in m^3
    private Supplier supplier;

public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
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
 * Represents a warehouse that stores products.
 */
class Warehouse {
    private String address;
    private double surfaceArea; // in m²
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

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
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    /**
     * Retrieves a list of all toxic product names present in this warehouse.
     * 
     * @return A list of names of toxic products, or an empty list if no toxic products are found.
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
     * Retrieves a list of all unique suppliers whose products are stored in this warehouse.
     * 
     * @return A list of unique supplier names, or an empty list if no products are found.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier().getName());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within this warehouse.
     * 
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the specified supplier, or 0 if none are found.
     */
    public double countVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Product product : products) {
            if (product.getSupplier().getName().equals(supplierName)) {
                totalVolume += product.getVolume();
            }
        }
        return totalVolume;
    }

    /**
     * Verifies if this warehouse contains a specific product by its name.
     * 
     * @param productName The name of the product to check.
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

    /**
     * Verifies if any warehouse contains a specific product by its name and returns the warehouse's address.
     * 
     * @param productName The name of the product to check.
     * @return A list of addresses of warehouses containing the product, or an empty list if none are found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                locations.add(this.getAddress());
                break; // Assuming one warehouse can contain the product once for this case
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-30 10:11:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
