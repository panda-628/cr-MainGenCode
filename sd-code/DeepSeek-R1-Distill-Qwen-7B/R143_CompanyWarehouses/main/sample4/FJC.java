import java.util.ArrayList;
import java.util.List;
import java.util.Set;

 class Product {
    private String name;
    private double volume;
    private boolean isToxic;
    private Supplier supplier;

public Product() {
    }
    public Product(String name, double volume, boolean isToxic, Supplier supplier) {
        this.name = name;
        this.volume = volume;
        this.isToxic = isToxic;
        this.supplier = supplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public boolean isToxic() {
        return isToxic;
    }

    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }
}

 class Warehouse {
    private List<Product> products;
    private String address;
    private double surfaceArea;

public Warehouse() {
    }
    public Warehouse(List<Product> products, String address, double surfaceArea) {
        this.products = products;
        this.address = address;
        this.surfaceArea = surfaceArea;
    }

    public List<Product> getProducts() {
        return products;
    }

    public String getAddress() {
        return address;
    }

    public double getSurfaceArea() {
        return surfaceArea;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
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

    public List<Product> getProducts() {
        List<Product> allProducts = new ArrayList<>();
        for (Warehouse w : warehouses) {
            allProducts.addAll(w.getProducts());
        }
        return allProducts;
    }

    public String getAddressOfWarehouse(Warehouse warehouse) {
        return warehouse.getAddress();
    }

    public double getSurfaceAreaOfWarehouse(Warehouse warehouse) {
        return warehouse.getSurfaceArea();
    }
}

 class WarehouseUtils {
public WarehouseUtils() {
    }
    public static List<String> getToxicProductNames(Warehouse warehouse) {
        List<String> toxicNames = new ArrayList<>();
        for (Product p : warehouse.getProducts()) {
            if (p.isToxic()) {
                toxicNames.add(p.getName());
            }
        }
        return toxicNames;
    }

    public static List<Supplier> getUniqueSuppliers(Warehouse warehouse) {
        Set<Supplier> suppliers = new HashSet<>();
        for (Product p : warehouse.getProducts()) {
            suppliers.add(p.getSupplier());
        }
        return new ArrayList<>(suppliers);
    }

    public static int countTotalVolumeBySupplier(String supplierName, Company company) {
        int total = 0;
        for (Warehouse w : company.getWarehouses()) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().getName().equalsIgnoreCase(supplierName)) {
                    total += p.getVolume();
                }
            }
        }
        return total;
    }

    public static boolean containsProductByName(Warehouse warehouse, String productName) {
        for (Product p : warehouse.getProducts()) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public static List<Warehouse> findWarehousesWithProduct(String productName, Company company) {
        List<Warehouse> result = new ArrayList<>();
        for (Warehouse w : company.getWarehouses()) {
            for (Product p : w.getProducts()) {
                if (p.getName().equals(productName)) {
                    result.add(w);
                    break;
                }
            }
        }
        return result;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:40:27
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:9: 错误: 找不到符号
    private Supplier supplier;
            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:11: 错误: 找不到符号
    public Product(String name, double volume, boolean isToxic, Supplier supplier) {
                                                                ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:42: 错误: 找不到符号
    public Supplier getSupplier() {
           ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:46: 错误: 找不到符号
    public void setSupplier(Supplier supplier) {
                            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:130: 错误: 找不到符号
    public static List<Supplier> getUniqueSuppliers(Warehouse warehouse) {
                       ^
  符号:   类 Supplier
  位置: 类 WarehouseUtils
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:131: 错误: 找不到符号
        Set<Supplier> suppliers = new HashSet<>();
            ^
  符号:   类 Supplier
  位置: 类 WarehouseUtils
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample4\src\FJC.java:131: 错误: 找不到符号
        Set<Supplier> suppliers = new HashSet<>();
                                      ^
  符号:   类 HashSet
  位置: 类 WarehouseUtils
7 个错误
=== END COMPILE LOG ===*/
