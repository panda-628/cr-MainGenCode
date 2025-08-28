import java.util.*;
import java.util.stream.Collectors;

class Product {
    private String name;
    private double volume;
    private Supplier supplier;
    private boolean isToxic;

public Product() {
    }
    public Product(String name, double volume, Supplier supplier, boolean isToxic) {
        this.name = name;
        this.volume = volume;
        this.supplier = supplier;
        this.isToxic = isToxic;
    }

    public String getName() {
        return name;
    }

    public double getVolume() {
        return volume;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public boolean isToxic() {
        return isToxic;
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

    public String getAddress() {
        return address;
    }
}

class Warehouse {
    private double surface;
    private String address;
    private List<Product> products;

public Warehouse() {
        this.products = new ArrayList<>();
    }
    public Warehouse(double surface, String address) {
        this.surface = surface;
        this.address = address;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public List<String> getToxicProducts() {
        return products.stream()
                .filter(Product::isToxic)
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public List<String> getUniqueSuppliers() {
        return products.stream()
                .map(Product::getSupplier)
                .map(Supplier::getName)
                .distinct()
                .collect(Collectors.toList());
    }

    public boolean containsProduct(String productName) {
        return products.stream()
                .anyMatch(product -> product.getName().equals(productName));
    }

    public List<String> getProductLocations(String productName) {
        List<String> locations = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                locations.add("Warehouse Address: " + address + ", Surface: " + surface + "m²");
                break;
            }
        }
        return locations;
    }
}

class Company {
    private List<Warehouse> warehouses;

    public Company() {
        this.warehouses = new ArrayList<>();
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehouses.remove(warehouse);
    }

    public double getTotalVolumeBySupplier(String supplierName) {
        return warehouses.stream()
                .flatMap(warehouse -> warehouse.getProducts().stream())
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                .mapToDouble(Product::getVolume)
                .sum();
    }
}
/*=== COMPILE LOG ===
2025-06-29 23:53:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:120: 错误: 找不到符号
                .flatMap(warehouse -> warehouse.getProducts().stream())
                                               ^
  符号:   方法 getProducts()
  位置: 类型为Warehouse的变量 warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:121: 错误: 找不到符号
                .filter(product -> product.getSupplier().getName().equals(supplierName))
                                          ^
  符号:   方法 getSupplier()
  位置: 类型为Object的变量 product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\R143_CompanyWarehouses_sample9\src\FJC.java:122: 错误: 不兼容的类型: 方法引用无效
                .mapToDouble(Product::getVolume)
                             ^
    无法将 类 Product中的 方法 getVolume应用到给定类型
      需要: 没有参数
      找到:    Object
      原因: 实际参数列表和形式参数列表长度不同
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
3 个错误
=== END COMPILE LOG ===*/
