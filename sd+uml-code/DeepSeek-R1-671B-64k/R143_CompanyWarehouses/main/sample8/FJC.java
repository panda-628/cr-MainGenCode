import java.util.ArrayList;
import java.util.Collections;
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
     * @param supplierName The name of the supplier to filter by.
     * @return The total volume of products from the supplier. Returns 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                for (ProductOccupation occupation : warehouse.getOccupations()) {
                    Product product = occupation.getProduct();
                    if (product != null && product.getSupplier() != null && 
                        product.getSupplier().getName().equals(supplierName)) {
                        totalVolume += occupation.getVolume();
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouse locations (city and address) where a specific product is stored.
     * @param productName The name of the product to search for.
     * @return A list of pairs containing city and address of warehouses where the product is found. Returns an empty list if the product is not found in any warehouse.
     */
    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Pair<String, String>> locations = new ArrayList<>();
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.containsProduct(productName)) {
                    locations.add(new Pair<>(warehouse.getCity(), warehouse.getAddress()));
                }
            }
        }
        return locations;
    }

    public static class Pair<A, B> {
        private final A first;
        private final B second;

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
}

class Warehouse {
    private String city;
    private String address;
    private Double surface;
    private List<ProductOccupation> occupations;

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
     * Retrieves a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names. Returns an empty list if no toxic products are found.
     */
    public List<String> getToxicProductNames() {
        if (occupations == null) return Collections.emptyList();
        List<String> toxicProducts = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        Collections.sort(toxicProducts);
        return toxicProducts;
    }

    /**
     * Retrieves the list of all unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers. Returns an empty list if the warehouse contains no products.
     */
    public List<Supplier> getUniqueSuppliers() {
        if (occupations == null) return Collections.emptyList();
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
     * Checks if this warehouse contains a product with the specified name.
     * @param productName The name of the product to check for.
     * @return true if the product is found, false otherwise.
     */
    public boolean containsProduct(String productName) {
        if (occupations == null) return false;
        for (ProductOccupation occupation : occupations) {
            Product product = occupation.getProduct();
            if (product != null && product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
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
    private double volume;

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
2025-06-27 13:11:00
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
