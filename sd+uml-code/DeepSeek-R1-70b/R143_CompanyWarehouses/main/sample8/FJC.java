import java.util.*;

class Supplier {
    private String name;
    private String address;

    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isToxic() { return isToxic; }
    public void setToxic(boolean toxic) { isToxic = toxic; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
}

class ProductOccupation {
    private double volume;
    private Product product;

    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

    public double getVolume() { return volume; }
    public void setVolume(double volume) { this.volume = volume; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}

class Warehouse {
    private String city;
    private String address;
    private double surface;
    private List<ProductOccupation> occupations;

    public Warehouse(String city, String address, double surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = new ArrayList<>();
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getSurface() { return surface; }
    public void setSurface(double surface) { this.surface = surface; }
    public List<ProductOccupation> getOccupations() { return occupations; }
    public void setOccupations(List<ProductOccupation> occupations) { this.occupations = occupations; }

    /**
     * Retrieves a list of all toxic product names present in this warehouse.
     * @return A list of product names that are toxic. Empty list if none or warehouse has no products.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicNames = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product.isToxic()) {
                toxicNames.add(product.getName());
            }
        }
        return toxicNames;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in this warehouse.
     * @return A list of unique Supplier objects. Empty list if warehouse contains no products.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            uniqueSuppliers.add(product.getSupplier());
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Verifies if this warehouse contains a specific product by product name.
     * @param productName The name of the product to check.
     * @return True if the product is found in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product.getName().equals(productName)) {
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

    public List<Warehouse> getWarehouses() { return warehouses; }
    public void setWarehouses(List<Warehouse> warehouses) { this.warehouses = warehouses; }

    /**
     * Counts the total volume of products supplied by a specific supplier within this company.
     * @param supplierName The name of the supplier to check.
     * @return The total volume of products supplied by the specified supplier. Returns 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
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
     * Finds all locations where a specific product is stored within this company.
     * @param productName The name of the product to locate.
     * @return A list of pairs (city, address) where the product is stored. Empty list if product is not found.
     */
    public List<Pair> findProductLocations(String productName) {
        List<Pair> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (ProductOccupation occupation : warehouse.getOccupations()) {
                Product product = occupation.getProduct();
                if (product.getName().equals(productName)) {
                    locations.add(new Pair(warehouse.getCity(), warehouse.getAddress()));
                    break; // No need to check other products in this warehouse
                }
            }
        }
        return locations;
    }

    public static class Pair {
        private String city;
        private String address;

        public Pair(String city, String address) {
            this.city = city;
            this.address = address;
        }

        public String getCity() { return city; }
        public String getAddress() { return address; }
    }
}
/*=== COMPILE LOG ===
2025-06-28 17:00:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
