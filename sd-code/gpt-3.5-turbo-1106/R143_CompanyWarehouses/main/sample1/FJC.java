import java.util.ArrayList;
import java.util.List;

class Supplier {
    private String name;
    private String address;

    // Getter and Setter methods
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

class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

    // Getter and Setter methods
public Product() {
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

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

    // Getter and Setter methods
public Warehouse() {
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
     * Retrieve a list of all toxic product names present in the warehouse.
     * @param 
     * @logic
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicProductNames.add(product.getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in the warehouse.
     * @param 
     * @logic
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        List<Supplier> uniqueSuppliers = new ArrayList<>();
        for (Product product : products) {
            if (!uniqueSuppliers.contains(product.getSupplier())) {
                uniqueSuppliers.add(product.getSupplier());
            }
        }
        return uniqueSuppliers;
    }

    /**
     * Verify that the warehouse contains a specific product by product name.
     * @param productName The name of the product to verify.
     * @return True if the product is in the warehouse, false otherwise.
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
    private List<Warehouse> warehouses;

    // Getter and Setter methods
public Company() {
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Verify that the company contains a specific product by product name and return its locations.
     * @param productName The name of the product to verify.
     * @return A list of warehouse cities and addresses where the product is found.
     */
    public List<String> getProductLocations(String productName) {
        List<String> productLocations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                productLocations.add(warehouse.getCity() + " - " + warehouse.getAddress());
            }
        }
        return productLocations;
    }

    /**
     * Count the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier.
     * @logic
     * @return The total volume of products supplied by the supplier.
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
}
/*=== COMPILE LOG ===
2025-06-29 15:27:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
