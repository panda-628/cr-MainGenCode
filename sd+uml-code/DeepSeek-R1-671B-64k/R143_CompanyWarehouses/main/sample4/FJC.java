import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier within the company.
     * @param supplierName The name of the supplier to filter products by.
     * @return Total volume of products from the supplier. Returns 0.0 if none found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        if (warehouses == null) return totalVolume;
        
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product != null && product.getSupplier() != null 
                    && supplierName.equals(product.getSupplier().getName())) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouses containing a specific product.
     * @param productName Name of the product to locate.
     * @return List of (city, address) pairs where the product is stored. Empty if not found.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        if (warehouses == null) return locations;
        
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
            }
        }
        return locations;
    }
}

class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getSurface() { return surface; }
    public void setSurface(Double surface) { this.surface = surface; }
    public List<ProductOccupation> getOccupations() { return occupations; }
    public void setOccupations(List<ProductOccupation> occupations) { this.occupations = occupations; }

    /**
     * Retrieves names of all toxic products in this warehouse.
     * @return List of toxic product names. Empty list if none exist.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.isToxic()) {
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
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.getSupplier() != null) {
                suppliers.add(product.getSupplier());
            }
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Checks if this warehouse contains a product by name.
     * @param productName Name of the product to check.
     * @return true if product exists, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && productName.equals(product.getName())) {
                return true;
            }
        }
        return false;
    }
}

class ProductOccupation {
    private Double volume;
    private Product product;

    public Double getVolume() { return volume; }
    public void setVolume(Double volume) { this.volume = volume; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isToxic() { return isToxic; }
    public void setToxic(boolean toxic) { isToxic = toxic; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
}

class Supplier {
    private String name;
    private String address;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }
}
/*=== COMPILE LOG ===
2025-06-27 13:10:40
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
