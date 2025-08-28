import java.util.*;

 class Company {
    private Map<String, Warehouse> warehouses = new HashMap<>();

public Company() {
    }
    public void addWarehouse(Warehouse warehouse) {
        warehouses.put(warehouse.getCity(), warehouse);
    }

    public void removeWarehouse(String city) {
        warehouses.remove(city);
    }

    /**
     * Retrieves the names of all toxic products in a specified warehouse.
     * @param city The city of the warehouse to check.
     * @return List of toxic product names, sorted by name. Returns an empty list if the warehouse does not exist or has no toxic products.
     */
    public List<String> getToxicProductNamesInWarehouse(String city) {
        if (!warehouses.containsKey(city)) {
            return new ArrayList<>();
        }
        List<String> toxicNames = new ArrayList<>();
        for (Product product : warehouses.get(city).getProducts()) {
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        Collections.sort(toxicNames);
        return toxicNames;
    }

    /**
     * Retrieves unique suppliers of products stored in a specified warehouse.
     * @param city The city of the warehouse to check.
     * @return Set of unique suppliers. Returns an empty set if the warehouse does not exist or has no products.
     */
    public Set<Supplier> getUniqueSuppliersInWarehouse(String city) {
        if (!warehouses.containsKey(city)) {
            return new HashSet<>();
        }
        Set<Supplier> suppliers = new HashSet<>();
        for (Product product : warehouses.get(city).getProducts()) {
            suppliers.add(product.getSupplier());
        }
        return suppliers;
    }

    /**
     * Calculates the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier to query.
     * @return Total volume of products. Returns 0.0 if no products are found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses.values()) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Checks if a specific product exists in a warehouse.
     * @param city The city of the warehouse to check.
     * @param productName The name of the product to search for.
     * @return true if the product exists in the warehouse, false otherwise.
     */
    public boolean hasProductInWarehouse(String city, String productName) {
        if (!warehouses.containsKey(city)) {
            return false;
        }
        for (Product product : warehouses.get(city).getProducts()) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finds all warehouses storing a specific product.
     * @param productName The name of the product to locate.
     * @return List of locations (city and address) where the product is stored. Returns an empty list if the product is not found.
     */
    public List<String[]> getProductLocations(String productName) {
        List<String[]> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses.values()) {
            boolean found = false;
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equals(productName)) {
                    found = true;
                    break;
                }
            }
            if (found) {
                locations.add(new String[]{warehouse.getCity(), warehouse.getAddress()});
            }
        }
        return locations;
    }
}

class Warehouse {
    private String city;
    private double surface;
    private String address;
    private List<Product> products = new ArrayList<>();

public Warehouse() {
    }
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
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
}

class Product {
    private Supplier supplier;
    private String name;
    private boolean isToxic;
    private double volume;

public Product() {
    }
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
}

class Supplier {
    private String name;
    private String address;

public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return Objects.equals(name, supplier.name) && Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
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
/*=== COMPILE LOG ===
2025-07-01 17:15:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
