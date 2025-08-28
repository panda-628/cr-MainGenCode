import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

class Product {
    private String name;
    private Supplier supplier;
    private boolean toxic;
    private double volume;

public Product() {
    }
    public Product(String name, Supplier supplier, boolean toxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.toxic = toxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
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

class Warehouse {
    private String address;
    private double surfaceArea;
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

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    /**
     * Retrieves a list of all toxic product names present in this warehouse.
     * 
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
     * Retrieves a list of all unique suppliers whose products are stored in this warehouse.
     * 
     * @return A list of unique supplier names. Returns an empty list if the warehouse contains no products.
     */
    public List<String> getUniqueSuppliers() {
        Set<String> supplierNames = new HashSet<>();
        for (Product product : products) {
            if (product.getSupplier() != null) {
                supplierNames.add(product.getSupplier().getName());
            }
        }
        return new ArrayList<>(supplierNames);
    }

    /**
     * Checks if this warehouse contains a specific product by product name.
     * 
     * @param productName The name of the product to check.
     * @return True if the product is found in the warehouse, false otherwise.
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

class Company {
    private String name;
    private List<Warehouse> warehouses;

public Company() {
        this.warehouses = new ArrayList<>();
    }
    public Company(String name) {
        this.name = name;
        this.warehouses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        this.warehouses.add(warehouse);
    }

    /**
     * Calculates the total volume of products supplied by a specific supplier within this company.
     * 
     * @param supplierName The name of the supplier to find.
     * @return The total volume of products supplied by the specified supplier. Returns 0.0 if no products are found.
     */
    public double calculateTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier() != null && product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouse locations where a specific product is stored within this company.
     * 
     * @param productName The name of the product to find.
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
2025-06-29 20:46:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
