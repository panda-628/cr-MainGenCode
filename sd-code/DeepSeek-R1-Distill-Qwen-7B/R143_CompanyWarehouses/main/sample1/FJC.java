import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

 class Product {
    private String name;
    private Product supplier;
    private boolean isToxic;
    private double volume;

public Product() {
    }
    public Product(String name, Product supplier, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public Product getSupplier() {
        return supplier;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public double getVolume() {
        return volume;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSupplier(Product supplier) {
        this.supplier = supplier;
    }

    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}

 class Warehouse {
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
    }
    public Warehouse(String address, double surfaceArea, List<Product> products) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = products;
    }

    public String getAddress() {
        return address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public boolean containsProduct(String productName) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}

 class Company {
    private List<Warehouse> warehouses;

public Company() {
    }
    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<String> getToxicProductNames(Warehouse warehouse) {
        List<String> toxic = new ArrayList<>();
        for (Product p : warehouse.getProducts()) {
            if (p.isToxic()) {
                toxic.add(p.getName());
            }
        }
        return toxic;
    }

    public Set<String> getUniqueSuppliers(Warehouse warehouse) {
        Set<String> suppliers = new HashSet<>();
        for (Product p : warehouse.getProducts()) {
            suppliers.add(p.getSupplier().getName());
        }
        return suppliers;
    }

    public int countVolumeSupplied(String supplierName) {
        double total = 0;
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    total += p.getVolume();
                }
            }
        }
        return (int) total;
    }

    public List<Warehouse> getProductsByProduct(String productName) {
        List<Warehouse> results = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.containsProduct(productName)) {
                results.add(w);
            }
        }
        return results;
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:25:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/
