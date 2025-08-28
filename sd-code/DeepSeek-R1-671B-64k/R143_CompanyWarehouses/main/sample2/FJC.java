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
    private String name;
    private boolean toxic;
    private double volume;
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
 * Represents a warehouse storing products.
 */
 class Warehouse {
    private String id;
    private String city;
    private String address;
    private double surface;
    private List<Product> products = new ArrayList<>();

    public Warehouse() {
    }

    public Warehouse(String id, String city, String address, double surface) {
        this.id = id;
        this.city = city;
        this.address = address;
        this.surface = surface;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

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
     * Adds a product to the warehouse.
     * @param product The product to add
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Removes a product from the warehouse.
     * @param product The product to remove
     */
    public void removeProduct(Product product) {
        products.remove(product);
    }
}

/**
 * Represents a company with multiple warehouses.
 */
 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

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
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseId The ID of the warehouse to check
     * @return A list of toxic product names (with duplicates if multiple units exist).
     *         Returns an empty list if no toxic products are found or if the warehouse does not exist.
     */
    public List<String> getToxicProductNamesInWarehouse(String warehouseId) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        List<String> toxicNames = new ArrayList<>();
        for (Product product : warehouse.getProducts()) {
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return toxicNames;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseId The ID of the warehouse
     * @return A list of unique suppliers. Returns an empty list if the warehouse contains 
     *         no products or does not exist.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String warehouseId) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
            return new ArrayList<>();
        }
        Set<Supplier> supplierSet = new HashSet<>();
        for (Product product : warehouse.getProducts()) {
            supplierSet.add(product.getSupplier());
        }
        return new ArrayList<>(supplierSet);
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier to match
     * @return Total volume of matching products across all warehouses. Returns 0 if no matches found.
     */
    public double getTotalVolumeBySupplierName(String supplierName) {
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
     * Verifies if a warehouse contains a specific product by product name.
     * @param warehouseId The ID of the warehouse to check
     * @param productName The name of the product to search for
     * @return true if the warehouse exists and contains the product, false otherwise.
     */
    public boolean doesWarehouseContainProduct(String warehouseId, String productName) {
        Warehouse warehouse = findWarehouseById(warehouseId);
        if (warehouse == null) {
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
     * Finds all warehouse locations containing a specific product.
     * @param productName The name of the product to search for
     * @return A list of WarehouseLocation objects for warehouses containing the product. 
     *         Returns an empty list if the product is not found.
     */
    public List<WarehouseLocation> findWarehousesContainingProduct(String productName) {
        List<WarehouseLocation> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    locations.add(new WarehouseLocation(warehouse.getCity(), warehouse.getAddress()));
                    break; // Only one entry per warehouse needed
                }
            }
        }
        return locations;
    }

    /**
     * Helper method to find a warehouse by ID.
     * @param warehouseId The ID to search for
     * @return The matching warehouse or null if not found.
     */
    private Warehouse findWarehouseById(String warehouseId) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getId().equals(warehouseId)) {
                return warehouse;
            }
        }
        return null;
    }

    /**
     * Represents a warehouse location (city and address).
     */
    public static class WarehouseLocation {
        private String city;
        private String address;

        public WarehouseLocation(String city, String address) {
            this.city = city;
            this.address = address;
        }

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
    }
}is.address = address;
        }
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:14:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
