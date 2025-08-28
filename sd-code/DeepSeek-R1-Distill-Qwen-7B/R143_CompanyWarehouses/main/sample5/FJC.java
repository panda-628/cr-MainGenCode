import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

 class Product {
    private int id;
    private String name;
    private Supplier supplier;
    private double volume;
    private boolean toxic;
    private List<Product> containingWarehouses;

public Product() {
        this.containingWarehouses = new ArrayList<>();
    }
    public Product(int id, String name, Supplier supplier, double volume, boolean toxic) {
        this.id = id;
        this.name = name;
        this.supplier = supplier;
        this.volume = volume;
        this.toxic = toxic;
        this.containingWarehouses = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    public double getVolume() { return volume; }
    public void setVolume(double volume) { this.volume = volume; }
    public boolean isToxic() { return toxic; }
    public void setToxic(boolean toxic) { this.toxic = toxic; }

    public boolean isContainingWarehouse(Warehouse warehouse) {
        for (Warehouse w : containingWarehouses) {
            if (w.getId() == warehouse.getId()) {
                return true;
            }
        }
        return false;
    }

    public List<Product> getContainingWarehouses() {
        return containingWarehouses;
    }

    public void addContainingWarehouse(Warehouse warehouse) {
        containingWarehouses.add(warehouse);
    }
}

 class Warehouse {
    private int id;
    private String address;
    private double surfaceArea;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(int id, String address, double surfaceArea) {
        this.id = id;
        this.address = address;
        this.surfaceArea = surfaceArea;
        this.products = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getSurfaceArea() { return surfaceArea; }
    public void setSurfaceArea(double surfaceArea) { this.surfaceArea = surfaceArea; }
    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        if (product != null) {
            products.add(product);
            product.addContainingWarehouse(this);
        }
    }

    public Set<String> getSupplierNames() {
        Set<String> suppliers = new HashSet<>();
        for (Product p : products) {
            if (p.getSupplier() != null) {
                suppliers.add(p.getSupplier().getName());
            }
        }
        return suppliers;
    }

    public void setSupplierNames(Set<String> suppliers) {
        // Assuming this method is for updating, though not used in computational requirements
    }

    public String getSurfaceAreaString() {
        return String.format("%.2f", surfaceArea);
    }
}

 interface ComputationalRequirements {
    List<String> toxicProductsInWarehouse(Warehouse warehouse);
    List<String> uniqueSuppliersInWarehouse(Warehouse warehouse);
    double totalVolumeBySupplier(Supplier supplier);
    boolean productIsIn(Warehouse warehouse, String productName);
    List<String> productLocations(String productName);
}

 class ComputationalRequirementsImpl implements ComputationalRequirements {
    @Override
public ComputationalRequirementsImpl() {
    }
    public List<String> toxicProductsInWarehouse(Warehouse warehouse) {
        if (warehouse == null) {
            throw new NullPointerException("Warehouse is null");
        }
        List<String> toxic = new ArrayList<>();
        for (Product p : warehouse.getProducts()) {
            if (p.getToxic()) {
                toxic.add(p.getName());
            }
        }
        return toxic;
    }

    @Override
    public List<String> uniqueSuppliersInWarehouse(Warehouse warehouse) {
        if (warehouse == null) {
            throw new NullPointerException("Warehouse is null");
        }
        Set<String> suppliers = new HashSet<>();
        for (Product p : warehouse.getProducts()) {
            if (p.getSupplier() != null) {
                suppliers.add(p.getSupplier().getName());
            }
        }
        return new ArrayList<>(suppliers);
    }

    @Override
    public double totalVolumeBySupplier(Supplier supplier) {
        if (supplier == null) {
            throw new NullPointerException("Supplier is null");
        }
        double total = 0.0;
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getSupplier().equals(supplier)) {
                    total += p.getVolume();
                }
            }
        }
        return total;
    }

    @Override
    public boolean productIsIn(Warehouse warehouse, String productName) {
        if (warehouse == null) {
            throw new NullPointerException("Warehouse is null");
        }
        for (Product p : warehouse.getProducts()) {
            if (p.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<String> productLocations(String productName) {
        if (productName == null || productName.isEmpty()) {
            throw new NullPointerException("Product name is null or empty");
        }
        List<String> locations = new ArrayList<>();
        for (Warehouse w : warehouses) {
            for (Product p : w.getProducts()) {
                if (p.getName().equals(productName)) {
                    locations.add(w.getAddress());
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:10: 错误: 找不到符号
    private Supplier supplier;
            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:15: 错误: 找不到符号
    public Product(int id, String name, Supplier supplier, double volume, boolean toxic) {
                                        ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:28: 错误: 找不到符号
    public Supplier getSupplier() { return supplier; }
           ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:29: 错误: 找不到符号
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
                            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:105: 错误: 找不到符号
    double totalVolumeBySupplier(Supplier supplier);
                                 ^
  符号:   类 Supplier
  位置: 接口 ComputationalRequirements
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:140: 错误: 找不到符号
    public double totalVolumeBySupplier(Supplier supplier) {
                                        ^
  符号:   类 Supplier
  位置: 类 ComputationalRequirementsImpl
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:36: 错误: 不兼容的类型: Product无法转换为Warehouse
        for (Warehouse w : containingWarehouses) {
                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:49: 错误: 不兼容的类型: Warehouse无法转换为Product
        containingWarehouses.add(warehouse);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:84: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:118: 错误: 找不到符号
            if (p.getToxic()) {
                 ^
  符号:   方法 getToxic()
  位置: 类型为Product的变量 p
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:130: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 ComputationalRequirementsImpl
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:145: 错误: 找不到符号
        for (Warehouse w : warehouses) {
                           ^
  符号:   变量 warehouses
  位置: 类 ComputationalRequirementsImpl
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample5\src\FJC.java:174: 错误: 找不到符号
        for (Warehouse w : warehouses) {
                           ^
  符号:   变量 warehouses
  位置: 类 ComputationalRequirementsImpl
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
13 个错误
=== END COMPILE LOG ===*/
