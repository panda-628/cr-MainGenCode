import java.util.*;

class Company {
    private List<Warehouse> warehouses = new ArrayList<>();

    /**
     * Retrieve the list of warehouses.
     * @return A list of warehouses managed by the company.
     */
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    /**
     * Set the list of warehouses.
     * @param warehouses The list of warehouses to set.
     */
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier across all warehouses.
     * @param supplierName The name of the supplier.
     * @return The total volume of products supplied by the given supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += occupation.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Find the locations (city and address) of warehouses containing a specific product.
     * @param productName The name of the product.
     * @return A list of pairs containing the city and address of warehouses with the product.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product.getName().equals(productName)) {
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                }
            }
        }
        return locations;
    }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations = new ArrayList<>();

    /**
     * Retrieve the city of the warehouse.
     * @return The city where the warehouse is located.
     */
    public String getCity() {
        return city;
    }

    /**
     * Set the city of the warehouse.
     * @param city The city to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Retrieve the address of the warehouse.
     * @return The address of the warehouse.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the warehouse.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Retrieve the surface area of the warehouse.
     * @return The surface area in square meters.
     */
    public double getSurface() {
        return surface;
    }

    /**
     * Set the surface area of the warehouse.
     * @param surface The surface area to set.
     */
    public void setSurface(double surface) {
        this.surface = surface;
    }

    /**
     * Retrieve the list of product occupations in the warehouse.
     * @return A list of product occupations.
     */
    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    /**
     * Set the list of product occupations in the warehouse.
     * @param occupations The list of product occupations to set.
     */
    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Add a product occupation to the warehouse.
     * @param occupation The product occupation to add.
     */
    public void addProductOccupation(ProductOccupation occupation) {
        occupations.add(occupation);
    }

    /**
     * Retrieve a list of all toxic product names in the warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieve a list of all unique suppliers whose products are stored in the warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            uniqueSuppliers.add(occupation.getProduct().getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Check if the warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product is found; false otherwise.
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

class ProductOccupation {
    private double volume;
    private Product product;

    /**
     * Retrieve the volume of the product occupation.
     * @return The volume in cubic meters.
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Set the volume of the product occupation.
     * @param volume The volume to set.
     */
    public void setVolume(double volume) {
        this.volume = volume;
    }

    /**
     * Retrieve the product associated with the occupation.
     * @return The product.
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Set the product associated with the occupation.
     * @param product The product to set.
     */
    public void setProduct(Product product) {
        this.product = product;
    }
}

class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    /**
     * Retrieve the name of the product.
     * @return The name of the product.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the product.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Check if the product is toxic.
     * @return True if the product is toxic; false otherwise.
     */
    public boolean isToxic() {
        return isToxic;
    }

    /**
     * Set the toxicity of the product.
     * @param isToxic The toxicity flag to set.
     */
    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    /**
     * Retrieve the supplier of the product.
     * @return The supplier.
     */
    public Supplier getSupplier() {
        return supplier;
    }

    /**
     * Set the supplier of the product.
     * @param supplier The supplier to set.
     */
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
        supplier.addProduct(this); // Maintain bidirectional relationship
    }
}

class Supplier {
    private String name;
    private String address;
    private List<Product> products = new ArrayList<>();

    /**
     * Retrieve the name of the supplier.
     * @return The name of the supplier.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the supplier.
     * @param name The name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieve the address of the supplier.
     * @return The address of the supplier.
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the address of the supplier.
     * @param address The address to set.
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Add a product to the supplier's list of products.
     * @param product The product to add.
     */
    public void addProduct(Product product) {
        products.add(product);
    }

    /**
     * Retrieve the list of products supplied by the supplier.
     * @return A list of products.
     */
    public List<Product> getProducts() {
        return products;
    }
}

// Utility class for storing pairs
class Pair<K, V> {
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
/*=== COMPILE LOG ===
2025-07-02 15:36:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
