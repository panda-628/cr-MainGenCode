import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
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
     * @return The total volume of products supplied by the given supplier. Returns 0 if no products are found.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0.0;
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                List<ProductOccupation> occupations = warehouse.getOccupations();
                if (occupations != null) {
                    for (ProductOccupation occupation : occupations) {
                        Product product = occupation.getProduct();
                        if (product != null) {
                            Supplier supplier = product.getSupplier();
                            if (supplier != null && supplierName.equals(supplier.getName())) {
                                Double volume = occupation.getVolume();
                                if (volume != null) {
                                    totalVolume += volume;
                                }
                            }
                        }
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Finds all warehouse locations (city and address) where a specific product is stored.
     * @param productName The name of the product to search for.
     * @return A list of pairs containing the city and address of each warehouse where the product is found. Returns an empty list if the product is not found.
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
     * @return A list of toxic product names. Returns an empty list if none are found.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProducts = new ArrayList<>();
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                Product product = occupation.getProduct();
                if (product != null && product.isToxic()) {
                    toxicProducts.add(product.getName());
                }
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a list of unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers. Returns an empty list if the warehouse contains no products.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                Product product = occupation.getProduct();
                if (product != null) {
                    Supplier supplier = product.getSupplier();
                    if (supplier != null) {
                        suppliers.add(supplier);
                    }
                }
            }
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Checks if this warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return true if the product is found in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                Product product = occupation.getProduct();
                if (product != null && productName.equals(product.getName())) {
                    return true;
                }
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
2025-06-27 13:10:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
