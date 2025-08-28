import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

 class Company {
    private List<Warehouse> warehouses;

    public Company(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public int countTotalVolumeBySupplier(String supplierName) {
        double total = 0;
        for (Warehouse w : getWarehouses()) {
            for (ProductOccupation oc : w.getOccupations()) {
                Product product = oc.getProduct();
                if (product.getSupplier().getName().equals(supplierName)) {
                    total += oc.getVolume();
                }
            }
        }
        return total > 0 ? new ArrayList<>(1) : Collections.emptyList();
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation oc : getOccupations()) {
            Product product = oc.getProduct();
            if (product.getName().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Pair<String, String>> findProductLocations(String productName) {
        List<Warehouse> foundWarehouses = new ArrayList<>();
        for (Warehouse w : getWarehouses()) {
            if (w.containsProduct(productName)) {
                foundWarehouses.add(w);
            }
        }
        List<Pair<String, String>> result = new ArrayList<>();
        for (Warehouse w : foundWarehouses) {
            result.add(new Pair<>(w.getCity(), w.getAddress()));
        }
        return result;
    }
}

 class Warehouse {
    private City city;
    private Address address;
    private String surface;
    private List<ProductOccupation> occupations;

    public Warehouse(City city, Address address, String surface) {
        this.city = city;
        this.address = address;
        this.surface = surface;
        this.occupations = new ArrayList<>();
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getSurface() {
        return surface;
    }

    public void setSurface(String surface) {
        this.surface = surface;
    }

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    public boolean getToxicProductNames() {
        List<String> names = new ArrayList<>();
        for (ProductOccupation oc : getOccupations()) {
            Product product = oc.getProduct();
            if (product.isToxic()) {
                names.add(product.getName());
            }
        }
        return names;
    }

    public List<Supplier> getUniqueSuppliers() {
        Set<Supplier> suppliers = new HashSet<>();
        for (ProductOccupation oc : getOccupations()) {
            suppliers.add(oc.getProduct().getSupplier());
        }
        return new ArrayList<>(suppliers);
    }
}

 class ProductOccupation {
    private Product product;
    private Double volume;

    public ProductOccupation(Product product, Double volume) {
        this.product = product;
        this.volume = volume;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }
}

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
/*=== COMPILE LOG ===
2025-06-29 03:12:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:44: 错误: 找不到符号
    public List<Pair<String, String>> findProductLocations(String productName) {
                ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:60: 错误: 找不到符号
    private City city;
            ^
  符号:   类 City
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:61: 错误: 找不到符号
    private Address address;
            ^
  符号:   类 Address
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:65: 错误: 找不到符号
    public Warehouse(City city, Address address, String surface) {
                     ^
  符号:   类 City
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:65: 错误: 找不到符号
    public Warehouse(City city, Address address, String surface) {
                                ^
  符号:   类 Address
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:72: 错误: 找不到符号
    public City getCity() {
           ^
  符号:   类 City
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:76: 错误: 找不到符号
    public void setCity(City city) {
                        ^
  符号:   类 City
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:80: 错误: 找不到符号
    public Address getAddress() {
           ^
  符号:   类 Address
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:84: 错误: 找不到符号
    public void setAddress(Address address) {
                           ^
  符号:   类 Address
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:115: 错误: 找不到符号
    public List<Supplier> getUniqueSuppliers() {
                ^
  符号:   类 Supplier
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:153: 错误: 找不到符号
    private Supplier supplier;
            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:155: 错误: 找不到符号
    public Product(String name, boolean isToxic, Supplier supplier) {
                                                 ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:177: 错误: 找不到符号
    public Supplier getSupplier() {
           ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:181: 错误: 找不到符号
    public void setSupplier(Supplier supplier) {
                            ^
  符号:   类 Supplier
  位置: 类 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:31: 错误: 不兼容的类型: 条件表达式中的类型错误
        return total > 0 ? new ArrayList<>(1) : Collections.emptyList();
                                        ^
    无法推断ArrayList<>的类型参数
      原因: 不存在类型变量E的实例, 以使ArrayList<E>与int一致
  其中, E是类型变量:
    E扩展已在类 ArrayList中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:31: 错误: 找不到符号
        return total > 0 ? new ArrayList<>(1) : Collections.emptyList();
                                                ^
  符号:   变量 Collections
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:35: 错误: 找不到符号
        for (ProductOccupation oc : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:47: 错误: 找不到符号
            if (w.containsProduct(productName)) {
                 ^
  符号:   方法 containsProduct(String)
  位置: 类型为Warehouse的变量 w
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:51: 错误: 找不到符号
        List<Pair<String, String>> result = new ArrayList<>();
             ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:53: 错误: 找不到符号
            result.add(new Pair<>(w.getCity(), w.getAddress()));
                           ^
  符号:   类 Pair
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:112: 错误: 不兼容的类型: List<String>无法转换为boolean
        return names;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:116: 错误: 找不到符号
        Set<Supplier> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:116: 错误: 找不到符号
        Set<Supplier> suppliers = new HashSet<>();
            ^
  符号:   类 Supplier
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample10\src\FJC.java:116: 错误: 找不到符号
        Set<Supplier> suppliers = new HashSet<>();
                                      ^
  符号:   类 HashSet
  位置: 类 Warehouse
24 个错误
=== END COMPILE LOG ===*/
