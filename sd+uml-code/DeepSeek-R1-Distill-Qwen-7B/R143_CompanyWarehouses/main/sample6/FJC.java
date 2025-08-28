import java.util.ArrayList;
import java.util.List;

 class Company {
    private List<Warehouse> warehouses;

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public void setWarehouses(List<Warehouse> warehouses) {
        this.warehouses = warehouses;
    }

    public List<String> getToxicProductNames() {
        List<String> names = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product != null && product.isToxic()) {
                names.add(product.getName());
            }
        }
        return names;
    }

    public Set<String> getUniqueSuppliers() {
        Set<String> suppliers = new HashSet<>();
        for (ProductOccupation po : getOccupations()) {
            Supplier supplier = po.getSupplier();
            if (supplier != null) {
                suppliers.add(supplier.getName());
            }
        }
        return suppliers;
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product != null && product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Warehouse> findProductLocations(String productName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse warehouse : getWarehouses()) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse);
            }
        }
        return locations;
    }

    public int countTotalVolumeBySupplier(String supplierName) {
        int total = 0;
        for (Warehouse warehouse : getWarehouses()) {
            for (ProductOccupation po : warehouse.getOccupations()) {
                Product product = po.getProduct();
                if (product != null && supplierName.equalsIgnoreCase(product.getSupplier().getName())) {
                    total += po.getVolume();
                }
            }
        }
        return total;
    }
}

 class Warehouse {
    private List<ProductOccupation> occupations;

    public List<ProductOccupation> getOccupations() {
        return occupations;
    }

    public void setOccupations(List<ProductOccupation> occupations) {
        this.occupations = occupations;
    }

    public List<String> getUniqueSuppliers() {
        Set<String> suppliers = new HashSet<>();
        for (ProductOccupation po : getOccupations()) {
            Supplier supplier = po.getSupplier();
            if (supplier != null) {
                suppliers.add(supplier.getName());
            }
        }
        return new ArrayList<>(suppliers);
    }

    public String getToxicProductNames() {
        List<String> names = new ArrayList<>();
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product != null && product.isToxic()) {
                names.add(product.getName());
            }
        }
        return names;
    }

    public boolean containsProduct(String productName) {
        for (ProductOccupation po : getOccupations()) {
            Product product = po.getProduct();
            if (product != null && product.getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public List<Warehouse> findProductLocations(String productName) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse warehouse : getWarehouses()) {
            if (warehouse.containsProduct(productName)) {
                locations.add(warehouse);
            }
        }
        return locations;
    }
}

 class Product {
    private String name;
    private boolean isToxic;
    private Supplier supplier;

    public String getName() {
        return name;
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

    public String toString() {
        return name;
    }
}

 class Supplier {
    private String name;
    private String address;

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String toString() {
        return "Supplier: " + name + ", Address: " + address;
    }
}

 class ProductOccupation {
    private Product product;
    private Double volume;
    private Supplier supplier;

    public Product getProduct() {
        return product;
    }

    public Double getVolume() {
        return volume;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public String toString() {
        return "Product: " + product.getName() + ", Volume: " + volume;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:12:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:26: 错误: 找不到符号
    public Set<String> getUniqueSuppliers() {
           ^
  符号:   类 Set
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:17: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:27: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:27: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:28: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:29: 错误: 找不到符号
            Supplier supplier = po.getSupplier();
                                  ^
  符号:   方法 getSupplier()
  位置: 类型为ProductOccupation的变量 po
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:38: 错误: 找不到符号
        for (ProductOccupation po : getOccupations()) {
                                    ^
  符号:   方法 getOccupations()
  位置: 类 Company
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:83: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:83: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 Warehouse
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:85: 错误: 找不到符号
            Supplier supplier = po.getSupplier();
                                  ^
  符号:   方法 getSupplier()
  位置: 类型为ProductOccupation的变量 po
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:101: 错误: 不兼容的类型: List<String>无法转换为String
        return names;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:116: 错误: 找不到符号
        for (Warehouse warehouse : getWarehouses()) {
                                   ^
  符号:   方法 getWarehouses()
  位置: 类 Warehouse
12 个错误
=== END COMPILE LOG ===*/
