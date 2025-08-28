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

    // Getters and setters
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

    // Ensure uniqueness in sets
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Supplier supplier = (Supplier) o;
        return name.equals(supplier.name) && address.equals(supplier.address);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + address.hashCode();
        return result;
    }
}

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

    // Getters and setters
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

    // Getters and setters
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
     * Retrieves all toxic product names in this warehouse.
     * @return List of toxic product names. Empty list if none found.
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
     * @return List of unique suppliers. Empty list if no products.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (Product product : products) {
            suppliers.add(product.getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Checks if a product exists in the warehouse by name.
     * @param productName Name of the product to find.
     * @return true if product exists, false otherwise.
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
     * Calculates total volume of products from a supplier.
     * @param supplierName Name of the supplier.
     * @return Total volume of products. 0 if no products found.
     */
    public double getTotalVolumeBySupplier(String supplierName) {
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

    // Helper class for product location results
    public static class LocationInfo {
        private String city;
        private String address;

        public LocationInfo(String city, String address) {
            this.city = city;
            this.address = address;
        }

        public String getCity() {
            return city;
        }

        public String getAddress() {
            return address;
        }
    }

    /**
     * Finds locations of a product by name across all warehouses.
     * @param productName Name of the product to locate.
     * @return List of LocationInfo objects (city, address). Empty if product not found.
     */
    public List<LocationInfo> findProductLocations(String productName) {
        List<LocationInfo> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProductByName(productName)) {
                locations.add(new LocationInfo(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }
}
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-07-01 17:13:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
