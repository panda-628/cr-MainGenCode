import java.util.*;

 class Product {
    private String name;
    private Supplier<String> supplier;
    private String address;
    private double volume;
    private boolean isToxic;

    public Product() {
    }

    public Product(String name, Supplier<String> supplier, String address, double volume, boolean isToxic) {
        this.name = name;
        this.supplier = supplier;
        this.address = address;
        this.volume = volume;
        this.isToxic = isToxic;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Supplier<String> getSupplier() {
        return supplier;
    }

    @Override
    public void setSupplier(Supplier<String> supplier) {
        this.supplier = supplier;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public double getVolume() {
        return volume;
    }

    @Override
    public void setVolume(double volume) {
        this.volume = volume;
    }

    @Override
    public boolean isToxic() {
        return isToxic;
    }

    @Override
    public void setIsToxic(boolean isToxic) {
        this.isToxic = isToxic;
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

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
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

    @Override
    public String getAddress() {
        return address;
    }

    @Override
    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public double getSurfaceArea() {
        return surfaceArea;
    }

    @Override
    public void setSurfaceArea(double surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    @Override
    public List<Product> getProducts() {
        return products;
    }

    @Override
    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public List<String> getToxicProductNames() {
        List<String> names = new ArrayList<>();
        for (Product product : products) {
            if (product.isToxic) {
                names.add(product.getName());
            }
        }
        Collections.sort(names);
        return names;
    }

    @Override
    public Set<String> getUniqueSuppliers() {
        Set<String> suppliers = new HashSet<>();
        for (Product product : products) {
            suppliers.add(product.getSupplier().getName());
        }
        return new HashSet<>(suppliers);
    }

    @Override
    public boolean hasProduct(String productName) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public void removeProduct(Product product) {
        products.remove(product);
    }
}

 class Company {
    private List<Warehouse> warehouses;

    public Company() {
    }

    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    @Override
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    @Override
    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    @Override
    public List<Product> getAllProducts() {
        return warehouses.stream()
            .flatMap(w -> w.getProducts().stream())
            .collect(Collectors.toList());
    }

    @Override
    public int countVolumeBySupplier(String supplierName) {
        return getAllProducts()
            .stream()
            .filter(p -> p.getSupplier().getName().equalsIgnoreCase(supplierName))
            .mapToInt(p -> p.getVolume())
            .sum();
    }

    @Override
    public boolean hasProduct(Warehouse warehouse, String productName) {
        if (warehouse == null || warehouse.getProducts().isEmpty()) {
            return false;
        }
        for (Product product : warehouse.getProducts()) {
            if (product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Warehouse> getProductLocations(String productName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse warehouse : warehouses) {
            for (Product product : warehouse.getProducts()) {
                if (product.getName().equalsIgnoreCase(productName)) {
                    locations.add(warehouse);
                    break;
                }
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:40:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:5: 错误: 类型Supplier不带有参数
    private Supplier<String> supplier;
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:13: 错误: 类型Supplier不带有参数
    public Product(String name, Supplier<String> supplier, String address, double volume, boolean isToxic) {
                                        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:32: 错误: 类型Supplier不带有参数
    public Supplier<String> getSupplier() {
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:37: 错误: 类型Supplier不带有参数
    public void setSupplier(Supplier<String> supplier) {
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:21: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:26: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:31: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:36: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:41: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:46: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:51: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:56: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:61: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:66: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:81: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:86: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:91: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:96: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:116: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:121: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:126: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:131: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:136: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:141: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:146: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:150: 错误: isToxic 在 Product 中是 private 访问控制
            if (product.isToxic) {
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:158: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:167: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:177: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:182: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:198: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:203: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:208: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:212: 错误: 找不到符号
            .collect(Collectors.toList());
                     ^
  符号:   变量 Collectors
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:215: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:220: 错误: 不兼容的类型: lambda 表达式中的返回类型错误
            .mapToInt(p -> p.getVolume())
                                      ^
    从double转换到int可能会有损失
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:224: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample9\src\FJC.java:237: 错误: 方法不会覆盖或实现超类型的方法
    @Override
    ^
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
38 个错误
=== END COMPILE LOG ===*/
