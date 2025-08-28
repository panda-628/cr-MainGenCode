import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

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

 class ProductOccupation {
    private double volume;
    private Product product;
    private Warehouse warehouse;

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

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        if (this.warehouse == warehouse) return;
        Warehouse previous = this.warehouse;
        this.warehouse = warehouse;
        if (previous != null) previous.removeProductOccupation(this);
        if (warehouse != null && !warehouse.getOccupations().contains(this)) {
            warehouse.addProductOccupation(this);
        }
    }
}

 class Warehouse {
    private String city;
    private String address;
    private double surface;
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

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return Collections.unmodifiableList(occupations);
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations.forEach(po -> po.setWarehouse(null));
        this.occupations.clear();
        if (occupations != null) {
            occupations.forEach(this::addProductOccupation);
        }
    }

    public void addProductOccupation(ProductOccupation po) {
        if (po != null && !occupations.contains(po)) {
            occupations.add(po);
            po.setWarehouse(this);
        }
    }

    public void removeProductOccupation(ProductOccupation po) {
        if (po != null && occupations.remove(po)) {
            po.setWarehouse(null);
        }
    }

    /**
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names. Returns empty list if none found.
     */
    public List<String> getToxicProductNames() {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .filter(product -> product != null && product.isToxic())
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    /**
     * Retrieve unique suppliers of products in this warehouse.
     * @return List of unique suppliers. Returns empty list if none found.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (ProductOccupation po : occupations) {
            Product product = po.getProduct();
            if (product != null && product.getSupplier() != null) {
                suppliers.add(product.getSupplier());
            }
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Check if warehouse contains a product by name.
     * @param productName Name of product to search for
     * @return true if product exists in warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        return occupations.stream()
                .map(ProductOccupation::getProduct)
                .anyMatch(p -> p != null && p.getName().equals(productName));
    }
}

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    public List<Warehouse> getWarehouses() {
        return Collections.unmodifiableList(warehouses);
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = new ArrayList<>(warehouses);
    }

    /**
     * Calculate total volume of products from a specific supplier.
     * @param supplierName Name of supplier to filter by
     * @return Total volume of matching products across all warehouses
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(w -> w.getOccupations().stream())
                .filter(po -> po.getProduct() != null 
                        && po.getProduct().getSupplier() != null 
                        && po.getProduct().getSupplier().getName().equals(supplierName))
                .mapToDouble(ProductOccupation::getVolume)
                .sum();
    }

    /**
     * Find all warehouses containing a specific product.
     * @param productName Name of product to locate
     * @return List of location pairs (city, address) where product exists
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.containsProduct(productName)) {
                locations.add(new Pair<>(w.getCity(), w.getAddress()));
            }
        }
        return locations;
    }

    public static class Pair<K, V> {
        private final K key;
        private final V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-27 13:10:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
