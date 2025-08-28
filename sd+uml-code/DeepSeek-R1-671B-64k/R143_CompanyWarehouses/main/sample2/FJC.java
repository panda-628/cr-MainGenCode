import java.util.*;
import java.util.stream.Collectors;

// Supplier class with equals and hashCode for uniqueness
class Supplier {
    private String name;
    private String address;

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
        return Objects.equals(name, supplier.name) && Objects.equals(address, supplier.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }
}

// Product class with properties and supplier reference
class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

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

// ProductOccupation linking Product to Warehouse with volume
class ProductOccupation {
    private Double volume;
    private Product product;

    public Double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}

// Warehouse class with methods for toxic products, suppliers, and product check
class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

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

    public Double getSurface() {
        return surface;
    }

    public void setSurface(Double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names, empty if none exist.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Product::isToxic)
                .map(Product::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Retrieve unique suppliers of products stored in this warehouse.
     * @return A list of unique suppliers, empty if none exist.
     */
    public List<Supplier> getUniqueSuppliers() {
        return occupations.stream()
                .map(po -> po.getProduct().getSupplier())
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Check if this warehouse contains a product with the specified name.
     * @param productName The name of the product to search for.
     * @return true if found, false otherwise.
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .anyMatch(po -> productName.equals(po.getProduct().getName()));
    }
}

// Company class with methods for volume calculation and product locations
class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Calculate the total volume of products supplied by a specific supplier.
     * @param supplierName Name of the supplier to filter by.
     * @return Total volume as a double. Returns 0.0 if no matches found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getOccupations().stream())
                .filter(po -> po.getProduct().getSupplier() != null 
                        && supplierName.equals(po.getProduct().getSupplier().getName()))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Find all warehouses storing a product with the specified name.
     * @param productName Name of the product to locate.
     * @return List of pairs containing city and address of matching warehouses.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.containsProduct(productName))
                .map(w -> new Pair<>(w.getCity(), w.getAddress()))
                .collect(Collectors.toList());
    }
}

// Helper Pair class for storing city and address tuples
class Pair<A, B> {
    private A first;
    private B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:10:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
