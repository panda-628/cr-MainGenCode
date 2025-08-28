import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
     * @param supplierName The name of the supplier to filter by
     * @return Total volume of products supplied by the specified supplier. Returns 0 if none found.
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
     * Finds all warehouse locations containing a product with the specified name.
     * @param productName Name of the product to search for
     * @return List of city-address pairs where the product is stored. Returns empty list if not found.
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
     * Retrieves names of all toxic products in this warehouse.
     * @return List of toxic product names. Returns empty list if none found.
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
     * Retrieves unique suppliers of products stored in this warehouse.
     * @return List of unique suppliers. Returns empty list if no products.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (ProductOccupation occupation : occupations) {
            suppliers.add(occupation.getProduct().getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    /**
     * Checks if warehouse contains a product with specified name.
     * @param productName Name of product to search for
     * @return true if product exists in warehouse, false otherwise
     */
    public boolean containsProduct(String productName) {
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().getName().equalsIgnoreCase(productName)) {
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
2025-06-27 13:10:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
