import java.util.*;
import java.util.stream.Collectors;

class Company {
    private List<Warehouse> warehouses;

    /**
     * Retrieves a list of all toxic product names present in a specific warehouse.
     * @param warehouseName The name of the warehouse.
     * @return A list of toxic product names or an empty list if no toxic products are found or the warehouse does not exist.
     */
    public List<String> getToxicProductNames(String warehouseName) {
        Optional<Warehouse> warehouse = warehouses.stream()
                .filter(w -> w.getName().equalsIgnoreCase(warehouseName))
                .findFirst();
        if (warehouse.isPresent()) {
            return warehouse.get().getToxicProductNames();
        }
        return Collections.emptyList();
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in a specific warehouse.
     * @param warehouseName The name of the warehouse.
     * @return A list of unique suppliers or an empty list if the warehouse contains no products or does not exist.
     */
    public List<Supplier> getUniqueSuppliers(String warehouseName) {
        Optional<Warehouse> warehouse = warehouses.stream()
                .filter(w -> w.getName().equalsIgnoreCase(warehouseName))
                .findFirst();
        if (warehouse.isPresent()) {
            return warehouse.get().getUniqueSuppliers();
        }
        return Collections.emptyList();
    }

    /**
     * Counts the total volume of products supplied by a specific supplier name within a specific company.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the supplier or 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getOccupations().stream())
                .filter(po -> po.getProduct().getSupplier().getName().equalsIgnoreCase(supplierName))
                .mapToDouble(po -> po.getVolume())
                .sum();
    }

    /**
     * Verifies that a warehouse contains a specific product by product name.
     * @param warehouseName The name of the warehouse.
     * @param productName The name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String warehouseName, String productName) {
        Optional<Warehouse> warehouse = warehouses.stream()
                .filter(w -> w.getName().equalsIgnoreCase(warehouseName))
                .findFirst();
        if (warehouse.isPresent()) {
            return warehouse.get().containsProduct(productName);
        }
        return false;
    }

    /**
     * Verifies that the company contains a specific product by product name and returns its locations.
     * @param productName The name of the product.
     * @return A list of warehouse cities and addresses if found; an empty list if the product is not found.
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

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;
    private String name;

    /**
     * Retrieves a list of toxic product names in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .filter(po -> po.getProduct().isToxic())
                .map(po -> po.getProduct().getName())
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a list of unique suppliers in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(po -> po.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Checks if the warehouse contains a specific product.
     * @param productName The name of the product.
     * @return true if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(po -> po.getProduct().getName().equalsIgnoreCase(productName));
    }

    // Getters and Setters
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

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class ProductOccupation {
    private double volume;
    private Product product;

    // Getters and Setters
    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    // Getters and Setters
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

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

class Supplier {
    private String name;
    private String address;

    // Getters and Setters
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
2025-06-28 21:53:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
