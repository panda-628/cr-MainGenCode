import java.util.*;

 class Product {
    private String name;
    private boolean isToxic;
    private double volume;
    private Supplier supplier;

public Product() {
    }
    public Product(String name, boolean isToxic, double volume, Supplier supplier) {
        this.name = name;
        this.isToxic = isToxic;
        this.volume = volume;
        this.supplier = supplier;
    }

    // Getters and Setters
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

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String getProductDetails() {
        return "Name: " + name + ", Toxic: " + isToxic + ", Volume: " + volume + ", Supplier: " + supplier.getName();
    }
}

 class Supplier {
    private String name;
    private String address;

public Supplier() {
    }
    public Supplier(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Getters and Setters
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

    public String getSupplierDetails() {
        return "Name: " + name + ", Address: " + address;
    }
}

 class Warehouse {
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

    // Getters and Setters
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public boolean hasProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                locations.add(address);
            }
        }
        return locations;
    }

    public String getWarehouseDetails() {
        return "Address: " + address + ", Surface Area: " + surfaceArea;
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public Warehouse getWarehouse(String city) {
        for (Warehouse warehouse : warehouses) {
            if (warehouse.getAddress().contains(city)) {
                return warehouse;
            }
        }
        return null;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    public double getTotalVolumeOfSupplier(String supplierName) {
        double totalVolume = 0;
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equals(supplierName)) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    public List<String> getToxicProductsInWarehouse(String city) {
        List<String> toxicProducts = new ArrayList<>();
        Warehouse warehouse = getWarehouse(city);
        if (warehouse != null) {
            for (Product product : warehouse.getProducts()) {
                if (product.isToxic()) {
                    toxicProducts.add(product.getName());
                }
            }
        }
        return toxicProducts;
    }

    public List<String> getUniqueSuppliersInWarehouse(String city) {
        List<String> uniqueSuppliers = new ArrayList<>();
        Warehouse warehouse = getWarehouse(city);
        if (warehouse != null) {
            for (Product product : warehouse.getProducts()) {
                if (!uniqueSuppliers.contains(product.getSupplier().getName())) {
                    uniqueSuppliers.add(product.getSupplier().getName());
                }
            }
        }
        return uniqueSuppliers;
    }
}
/*=== COMPILE LOG ===
2025-06-30 00:10:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
