import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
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

class Product {
    private String name;
    private boolean toxic;
    private double volume;
    private Supplier supplier;
    private Warehouse warehouse; // Back-reference for bidirectional relationship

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

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products = new ArrayList<>();

public Warehouse() {
    }
    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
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
     * Adds a product to this warehouse and sets the product's warehouse reference.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        if (!products.contains(product)) {
            products.add(product);
            product.setWarehouse(this);
        }
    }

    /**
     * Removes a product from this warehouse and clears the product's warehouse reference.
     * @param product The product to remove.
     */
    public void removeProduct(Product product) {
        if (products.remove(product)) {
            product.setWarehouse(null);
        }
    }

    /**
     * Retrieves names of all toxic products in this warehouse.
     * @return List of toxic product names; empty list if none found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return toxicNames;
    }

    /**
     * Retrieves unique suppliers of products in this warehouse.
     * @return Set of unique suppliers; empty set if none found.
     */
    public Set<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (Product product : products) {
            uniqueSuppliers.add(product.getSupplier());
        }
        return uniqueSuppliers;
    }

    /**
     * Checks if this warehouse contains a product by name.
     * @param productName Name of the product to check.
     * @return true if product exists, false otherwise.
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
    private List<Warehouse> warehouses = new ArrayList<>();

public Company() {
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    /**
     * Retrieves toxic product names in a specific warehouse.
     * @param city City of the warehouse.
     * @param address Address of the warehouse.
     * @return List of toxic product names; empty list if warehouse not found or no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(String city, String address) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return warehouse.getToxicProductNames();
            }
        }
        return new ArrayList<>();
    }

    /**
     * Retrieves unique suppliers for a specific warehouse.
     * @param city City of the warehouse.
     * @param address Address of the warehouse.
     * @return List of unique suppliers; empty list if warehouse not found or no products.
     */
    public List<Supplier> getUniqueSuppliersInWarehouse(String city, String address) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return new ArrayList<>(warehouse.getUniqueSuppliers());
            }
        }
        return new ArrayList<>();
    }

    /**
     * Calculates total volume of products from a supplier across all warehouses.
     * @param supplierName Name of the supplier.
     * @return Total volume; 0 if no products found.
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
     * Checks if a warehouse contains a specific product.
     * @param city City of the warehouse.
     * @param address Address of the warehouse.
     * @param productName Name of the product.
     * @return true if product exists in warehouse; false otherwise.
     */
    public boolean verifyProductInWarehouse(String city, String address, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return warehouse.containsProduct(productName);
            }
        }
        return false;
    }

    /**
     * Finds locations (city and address) of a product.
     * @param productName Name of the product.
     * @return List of locations formatted as "city, address"; empty list if product not found.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:11:37
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
