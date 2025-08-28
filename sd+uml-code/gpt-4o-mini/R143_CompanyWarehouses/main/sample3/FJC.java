import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a company that manages multiple warehouses.
 */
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
     * Count the total volume of products supplied by a specific supplier name within the company.
     * @param supplierName The name of the supplier to search for.
     * @return The total volume of products supplied by the specified supplier.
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
     * Verify that the company contains a specific product by name and return its locations.
     * @param productName The name of the product to search for.
     * @return A list of warehouse cities and addresses where the product is located.
     */
    public List<String> findProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse.getCity() + " - " + warehouse.getAddress());
            }
        }
        return locations;
    }
}

/**
 * Represents a warehouse that contains products.
 */
class Warehouse {
    private String city;
    private String address;
    private double surface; // in m²
    private List<ProductOccupation> occupations;

    public Warehouse(String city, String address, double surface) {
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
     * Retrieve a list of all toxic product names present in this warehouse.
     * @return A list of toxic product names.
     */
    public List<String> getToxicProductNames() {
        List<String> toxicProductNames = new ArrayList<>();
        for (ProductOccupation occupation : occupations) {
            if (occupation.getProduct().isToxic()) {
                toxicProductNames.add(occupation.getProduct().getName());
            }
        }
        return toxicProductNames;
    }

    /**
     * Retrieve the list of all unique suppliers whose products are stored in this warehouse.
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
     * Verify that this warehouse contains a specific product by name.
     * @param productName The name of the product to check.
     * @return True if the product exists in the warehouse, false otherwise.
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

/**
 * Represents a product occupation in a warehouse.
 */
class ProductOccupation {
    private double volume; // in m³
    private Product product;

    public ProductOccupation(double volume, Product product) {
        this.volume = volume;
        this.product = product;
    }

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
 * Represents a product with its details.
 */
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

/**
 * Represents a supplier of products.
 */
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
/*=== COMPILE LOG ===
2025-06-30 15:00:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
