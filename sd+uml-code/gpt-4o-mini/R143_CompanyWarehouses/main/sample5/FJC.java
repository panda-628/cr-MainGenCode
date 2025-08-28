import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company with multiple warehouses.
 */
class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    /**
     * Count the total volume of products supplied by a specific supplier.
     * @param supplierName The name of the supplier.
     * @return The total volume of products from the supplier.
     */
    public double countTotalVolumeBySupplier(String supplierName) {
        double totalVolume = 0;
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                for (ProductOccupation occupation : warehouse.getOccupations()) {
                    Product product = occupation.getProduct();
                    if (product.getSupplier().getName().equals(supplierName)) {
                        totalVolume += occupation.getVolume();
                    }
                }
            }
        }
        return totalVolume;
    }

    /**
     * Find locations of a specific product in the company's warehouses.
     * @param productName The name of the product.
     * @return A list of pairs containing the city and address of the warehouses containing the product.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        if (warehouses != null) {
            for (Warehouse warehouse : warehouses) {
                if (warehouse.containsProduct(productName)) {
                    locations.add(warehouse.getCity() + ", " + warehouse.getAddress());
                }
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse storing various products.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface;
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

    public double getSurface() {
        return surface;
    }

    public void setSurface(double surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Retrieve names of all toxic products in the warehouse.
     * @return A list of names of toxic products.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                if (occupation.getProduct().isToxic()) {
                    toxicProductNames.add(occupation.getProduct().getName());
                }
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve a list of unique suppliers whose products are stored in this warehouse.
     * @return A list of unique suppliers.
     */
    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> uniqueSuppliers = new HashSet<>();
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                uniqueSuppliers.add(occupation.getProduct().getSupplier());
            }
        }
        return new ArrayList<>(uniqueSuppliers);
    }

    /**
     * Check if the warehouse contains a specific product by its name.
     * @param productName The name of the product.
     * @return True if the product is in the warehouse, false otherwise.
     */
    public boolean containsProduct(String productName) {
        if (occupations != null) {
            for (ProductOccupation occupation : occupations) {
                if (occupation.getProduct().getName().equals(productName)) {
                    return true;
                }
            }
        }
        return false;
    }
}

/**
 * Represents the occupation of a product in a warehouse, including its volume.
 */
class ProductOccupation {
    private double volume;
    private Product product;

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
}

/**
 * Represents a product with properties such as name, toxicity, and supplier.
 */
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

/**
 * Represents a supplier with a name and an address.
 */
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
2025-06-30 14:56:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
