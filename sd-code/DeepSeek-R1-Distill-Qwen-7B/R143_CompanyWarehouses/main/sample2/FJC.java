import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class Product {
    private String name;
    private String supplierName;
    private String supplierAddress;
    private boolean isToxic;
    private double volume;

public Product() {
    }
    public Product(String name, String supplierName, String supplierAddress, boolean isToxic, double volume) {
        this.name = name;
        this.supplierName = supplierName;
        this.supplierAddress = supplierAddress;
        this.isToxic = isToxic;
        this.volume = volume;
    }

    public String getName() {
        return name;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierAddress() {
        return supplierAddress;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public double getVolume() {
        return volume;
    }
}

 class Warehouse {
    private String address;
    private double surfaceArea;
    private Set<Product> products;

public Warehouse() {
        this.products = new HashSet<>();
    }
    public Warehouse(String address, double surfaceArea) {
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new HashSet<>();
    }

    public String getAddress() {
        return address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public Set<Product> getProducts() {
        return products;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public boolean containsProduct(String productName) {
        for (Product p : products) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getToxicProductNames() {
        List<String> toxic = new ArrayList<>();
        for (Product p : products) {
            if (p.isToxic) {
                toxic.add(p.getName());
            }
        }
        return toxic;
    }

    public Set<String> getUniqueSuppliers() {
        Set<String> unique = new HashSet<>();
        for (Product p : products) {
            unique.add(p.getSupplierName());
        }
        return unique;
    }

    public double getTotalSupplierVolume(String supplierName) {
        return supplierVolumes.getOrDefault(supplierName, 0.0);
    }

    private Map<String, Double> supplierVolumes = new HashMap<>();

    public void addProductToWarehouse(Warehouse warehouse, Product p) {
        if (companyProducts.contains(p)) {
            supplierVolumes.put(p.getSupplierName(), supplierVolumes.get(p.getSupplierName()) + p.getVolume());
        } else {
            companyProducts.add(p);
            supplierVolumes.put(p.getSupplierName(), p.getVolume());
        }
    }
}

 class Company {
    private List<Warehouse> warehouses = new ArrayList<>();
    private Set<Product> companyProducts = new HashSet<>();
    private Map<String, Double> supplierVolumes = new HashMap<>();

    public Company() {
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void addProductToWarehouse(Warehouse warehouse, Product p) {
        if (companyProducts.contains(p)) {
            supplierVolumes.put(p.getSupplierName(), supplierVolumes.get(p.getSupplierName()) + p.getVolume());
        } else {
            companyProducts.add(p);
            supplierVolumes.put(p.getSupplierName(), p.getVolume());
        }
    }

    public Map<String, Double> getSupplierVolumes() {
        return supplierVolumes;
    }

    public List<String> getToxicProductNames() {
        List<String> toxic = new ArrayList<>();
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.isToxic) {
                    toxic.add(p.getName());
                }
            }
        }
        return toxic;
    }

    public Set<String> getUniqueSuppliers() {
        Set<String> unique = new HashSet<>();
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                unique.add(p.getSupplierName());
            }
        }
        return unique;
    }

    public List<Warehouse> getProductLocations(String productName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            if (w.getProducts().contains(productName)) {
                locations.add(w);
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:44
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:50: 错误: 找不到符号
        this.products = new HashSet<>();
                            ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:81: 错误: isToxic 在 Product 中是 private 访问控制
            if (p.isToxic) {
                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:89: 错误: 找不到符号
        Set<String> unique = new HashSet<>();
                                 ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:100: 错误: 找不到符号
    private Map<String, Double> supplierVolumes = new HashMap<>();
                                                      ^
  符号:   类 HashMap
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:103: 错误: 找不到符号
        if (companyProducts.contains(p)) {
            ^
  符号:   变量 companyProducts
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:106: 错误: 找不到符号
            companyProducts.add(p);
            ^
  符号:   变量 companyProducts
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:114: 错误: 找不到符号
    private Set<Product> companyProducts = new HashSet<>();
                                               ^
  符号:   类 HashSet
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:115: 错误: 找不到符号
    private Map<String, Double> supplierVolumes = new HashMap<>();
                                                      ^
  符号:   类 HashMap
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:145: 错误: isToxic 在 Product 中是 private 访问控制
                if (p.isToxic) {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample2\src\FJC.java:154: 错误: 找不到符号
        Set<String> unique = new HashSet<>();
                                 ^
  符号:   类 HashSet
  位置: 类 Company
10 个错误
=== END COMPILE LOG ===*/
