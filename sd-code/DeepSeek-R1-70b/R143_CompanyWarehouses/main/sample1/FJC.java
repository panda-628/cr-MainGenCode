import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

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
    private String city;
    private String address;
    private double surface;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        if (product != null) {
            this.products.add(product);
        }
    }

    public void removeProduct(Product product) {
        this.products.remove(product);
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
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names; empty list if none or warehouse doesn't exist.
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
     * @return A list of unique supplier names; empty list if no products or warehouse doesn't exist.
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
     * Verify that this warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @return True if the product is present, false otherwise.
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

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        if (warehouse != null) {
            this.warehouses.add(warehouse);
        }
    }

    public void removeWarehouse(Warehouse warehouse) {
        this.warehouses.remove(warehouse);
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Verify that the company contains a specific product by name and return its locations.
     * @param productName The name of the product to search for.
     * @return A list of warehouse addresses where the product is found; empty list if not found.
     */
    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }

    /**
     * Count the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier.
     * @return The total volume; 0 if no products from this supplier.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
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
}
/*=== COMPILE LOG ===
2025-06-29 20:54:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
