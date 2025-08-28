import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

 class Product {
    private String name;
    private Product supplier;
    private String address;
    private boolean isToxic;
    private double volume;

public Product() {
    }
    public Product(String name, Product supplier, String address, boolean isToxic, double volume) {
        this.name = name;
        this.supplier = supplier;
        this.address = address;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Product getSupplier() {
        return supplier;
    }

    public void setSupplier(Product supplier) {
        this.supplier = supplier;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setToxic(boolean isToxic) {
        this.isToxic = isToxic;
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

public Supplier() {
    }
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

 class Warehouse {
    private List<Product> products;
    private double surfaceArea;
    private String address;

public Warehouse() {
    }
    public Warehouse(List<Product> products, double surfaceArea, String address) {
        this.products = products;
        this.surfaceArea = surfaceArea;
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

 class Company {
    private List<Warehouse> warehouses;

public Company() {
    }
    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }
}

 class Location {
    private String city;
    private String address;

public Location() {
    }
    public Location(String city, String address) {
        this.city = city;
        this.address = address;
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
}

 class ComputationalMethods {
public ComputationalMethods() {
    }
    public List<String> getToxicProductNames(Warehouse warehouse) {
        List<String> toxicProducts = new ArrayList<>();
        for (Product p : warehouse.getProducts()) {
            if (p.isToxic()) {
                toxicProducts.add(p.getName());
            }
        }
        return toxicProducts;
    }

    public List<String> getUniqueSuppliers(Warehouse warehouse) {
        Set<String> uniqueSuppliers = new HashSet<>();
        for (Product p : warehouse.getProducts()) {
            uniqueSuppliers.add(p.getSupplier().getName());
        }
        List<String> uniqueSupplierList = new ArrayList<>(uniqueSuppliers);
        Collections.sort(uniqueSupplierList);
        return uniqueSupplierList;
    }

    public int countVolumeBySupplier(Supplier supplier) {
        int totalVolume = 0;
        for (Product p : Company.getProducts()) {
            if (p.getSupplier().getName().equals(supplier.getName())) {
                totalVolume += p.getVolume();
            }
        }
        return totalVolume;
    }

    public boolean hasProduct(Warehouse warehouse, String productName) {
        for (Product p : warehouse.getProducts()) {
            if (p.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Location> getProductLocations(Company company, String productName) {
        List<Location> locations = new ArrayList<>();
        for (Warehouse w : company.getWarehouses()) {
            for (Product p : w.getProducts()) {
                if (p.getName().equalsIgnoreCase(productName)) {
                    String address = w.getAddress();
                    String[] parts = address.split(", ");
                    if (parts.length > 0) {
                        String city = parts[0];
                        locations.add(new Location(city, address));
                    }
                    break;
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:40:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample3\src\FJC.java:177: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 ComputationalMethods
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample3\src\FJC.java:177: 错误: 找不到符号
        Set<String> uniqueSuppliers = new HashSet<>();
                                          ^
  符号:   类 HashSet
  位置: 类 ComputationalMethods
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample3\src\FJC.java:188: 错误: 找不到符号
        for (Product p : Company.getProducts()) {
                                ^
  符号:   方法 getProducts()
  位置: 类 Company
3 个错误
=== END COMPILE LOG ===*/
