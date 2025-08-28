import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier to query
     * @return Total cubic meter volume of products from the supplier. Returns 0 if none found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getOccupations().stream())
                .filter(po -> po.getProduct() != null && po.getProduct().getSupplier() != null)
                .filter(po -> po.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(po -> po.getVolume() != null ? po.getVolume() : 0.0)
                .sum();
    }

    /**
     * Locates all warehouses containing a specific product.
     * @param productName Name of the product to search
     * @return List of location pairs (city, address) where product is stored
     */
    public List<LocationPair> findProductLocations(String productName) {
        return warehouses.stream()
                .filter(w -> w.containsProduct(productName))
                .map(w -> new LocationPair(w.getCity(), w.getAddress()))
                .collect(Collectors.toList());
    }

    public static class LocationPair {
        private final String city;
        private final String address;

        public LocationPair(String city, String address) {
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
}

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
     * Retrieves toxic product names in this warehouse.
     * @return List of toxic product names, empty list if none exist
     */
    public List<String> getToxicProductNames() {
        if (occupations == null) return Collections.emptyList();
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Objects::nonNull)
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Gets unique suppliers for products in this warehouse.
     * @return Distinct list of suppliers, empty list if none exist
     */
    public List<Supplier> getUniqueSuppliers() {
        if (occupations == null) return Collections.emptyList();
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Objects::nonNull)
                .map(Product::getSupplier)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * Checks if product exists in warehouse.
     * @param productName Name of product to check
     * @return true if product exists, false otherwise
     */
    public boolean containsProduct(String productName) {
        if (occupations == null) return false;
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(Objects::nonNull)
                .anyMatch(p -> productName.equals(p.getName()));
    }
}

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
/*=== COMPILE LOG ===
2025-06-27 13:09:53
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
