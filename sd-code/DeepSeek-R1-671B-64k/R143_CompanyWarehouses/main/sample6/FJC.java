import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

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
     * Retrieves a list of all toxic product names present in the warehouse identified by the given city and address.
     * If the warehouse does not exist, returns an empty list.
     * @param city the city of the warehouse
     * @param address the address of the warehouse within the city
     * @return A list of toxic product names, or an empty list if the warehouse does not exist or has no toxic products.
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
     * Retrieves the list of all unique suppliers whose products are stored in the warehouse identified by the given city and address.
     * Uniqueness of suppliers is determined by both name and address.
     * @param city the city of the warehouse
     * @param address the address of the warehouse within the city
     * @return A list of unique suppliers. Returns an empty list if the warehouse does not exist or contains no products.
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
     * Counts the total volume of products supplied by a specific supplier name across all warehouses in the company.
     * The supplier name is matched exactly.
     * @param supplierName the name of the supplier
     * @return The total volume of products supplied by the given supplier. Returns 0.0 if no products are found.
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
     * Verifies that the warehouse identified by the given city and address contains a product with the given name.
     * @param city the city of the warehouse
     * @param address the address of the warehouse within the city
     * @param productName the name of the product to check
     * @return true if the warehouse exists and contains the product, false otherwise.
     */
    public boolean warehouseContainsProduct(String city, String address, String productName) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getCity().equals(city) && warehouse.getAddress().equals(address)) {
                return warehouse.containsProductByName(productName);
            }
        }
        return false;
    }

    /**
     * Finds all warehouse locations (city and address) that contain a product with the given name.
     * @param productName the name of the product to search for
     * @return A list of String arrays, each containing the city and address of a warehouse that has the product. 
     *         Returns an empty list if the product is not found in any warehouse.
     */
    public List<String[]> findProductLocations(String productName) {
        List<String[]> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProductByName(productName)) {
                locations.add(new String[]{warehouse.getCity(), warehouse.getAddress()});
            }
        }
        return locations;
    }
}

 class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<Product> products = new ArrayList<>();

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
     * Retrieves the list of all toxic product names in this warehouse.
     * This method checks each product in the warehouse and collects the names of toxic products.
     * @return A list of toxic product names. The list is empty if no toxic products are found.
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
     * Retrieves the set of unique suppliers of products in this warehouse.
     * Uniqueness is determined by the supplier's name and address.
     * @return A set of unique suppliers.
     */
    public Set<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (Product product : products) {
            suppliers.add(product.getSupplier());
        }
        return suppliers;
    }

    /**
     * Checks if this warehouse contains a product with the given name.
     * @param productName the name of the product to check
     * @return true if a product with the given name is found, false otherwise.
     */
    public boolean containsProductByName(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }
}

 class Product {
    private String name;
    private Supplier supplier;
    private boolean toxic;
    private double volume;

public Product() {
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
/*=== COMPILE LOG ===
2025-07-01 17:13:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
