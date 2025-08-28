import java.util.*;

class Supplier {
    private String name;
    private String address;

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
    private boolean isToxic;
    private Supplier supplier;

    public Product(String name, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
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

    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

class ProductOccupation {
    private Double volume;
    private Product product;

    public ProductOccupation(Double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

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

class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

    public Warehouse(String city, String address, Double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = new ArrayList<>();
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
     * @return A list of toxic product names; empty if none or warehouse doesn't exist.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProducts.add(occupation.getProduct().getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve a list of unique suppliers for products in this warehouse.
     * @return A list of unique suppliers; empty if no products or warehouse doesn't exist.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            uniqueSuppliers.add(occupation.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Check if this warehouse contains a specific product by name.
     * @param productName Name of the product to check.
     * @return True if product exists in warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equals(productName)) {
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

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier in the company.
     * @param supplierName Name of the supplier.
     * @return Total volume; 0 if no products found.
     */
    public Double countTotalVolumeBySupplier(String supplierName) {
        Double totalVolume = 0.0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                if (occupation.getProduct().getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Find all warehouse locations where a specific product is stored.
     * @param productName Name of the product.
     * @return List of warehouse cities and addresses; empty if not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }

    public static class Pair<K, V> {
        private K key;
        private V value;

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
2025-06-28 16:59:51
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
