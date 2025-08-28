import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a product with properties like name, toxicity, volume, and supplier.
 */
 class Product {
    private String name;
    private boolean toxic;
    private double volume;
    private Supplier supplier;

public Product() {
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
 * Represents a supplier with properties like name and address.
 */
 class Supplier {
    private String name;
    private String address;

public Supplier() {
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
 * Represents a warehouse with properties like surface, address, and a list of products.
 */
 class Warehouse {
    private double surface;
    private String address;
    private List<Product> products;

public Warehouse() {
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

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        if (products == null) {
            products = new ArrayList<>();
        }
        products.add(product);
    }

    public void removeProduct(Product product) {
        if (products != null) {
            products.remove(product);
        }
    }
}

/**
 * Represents a company with properties like a list of warehouses and methods to retrieve information about products and suppliers.
 */
 class Company {
    private List<Warehouse> warehouses;

public Company() {
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        if (warehouses == null) {
            warehouses = new ArrayList<>();
        }
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        if (warehouses != null) {
            warehouses.remove(warehouse);
        }
    }

    /**
     * Retrieves a list of toxic product names in a specific warehouse.
     * @param warehouseCity The city of the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames(String warehouseCity) {
        List<String> toxicProductNames = new ArrayList<>();
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.getAddress().contains(warehouseCity)) {
                    for (Product product : warehouse.getProducts()) {
                        if (product.isToxic()) {
                            toxicProductNames.add(product.getName());
                        }
                    }
                }
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieves a list of unique suppliers in a specific warehouse.
     * @param warehouseCity The city of the warehouse.
     * @return A list of unique supplier names.
     */
    public List<String> getUniqueSuppliers(String warehouseCity) {
        Set<String> uniqueSuppliers = new HashSet<>();
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.getAddress().contains(warehouseCity)) {
                    for (Product product : warehouse.getProducts()) {
                        uniqueSuppliers.add(product.getSupplier().getName());
                    }
                }
            }
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Retrieves the total volume of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return The total volume of products.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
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
     * Verifies if a product exists in a specific warehouse.
     * @param warehouseCity The city of the warehouse.
     * @param productName The name of the product.
     * @return true if the product exists, false otherwise.
     */
    public boolean containsProduct(String warehouseCity, String productName) {
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.getAddress().contains(warehouseCity)) {
                    for (Product product : warehouse.getProducts()) {
                        if (product.getName().equals(productName)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /**
     * Retrieves the locations (cities and addresses) where a product is stored.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                for (Product product : warehouse.getProducts()) {
                    if (product.getName().equals(productName)) {
                        locations.add(warehouse.getAddress());
                    }
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:06:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
