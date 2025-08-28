import java.util.ArrayList;
import java.util.List;

 interface Product {
    String getName();
    Supplier getSupplier();
    boolean isToxic();
    double getVolume();
    void setContainingWarehouses(List<Warehouse> containingWarehouses);
}

 interface Warehouse {
    double getSurfaceArea();
    String getAddress();
    List<Product> getProducts();
}

 interface Company {
    List<Warehouse> getWarehouses();
}

/**
 * Retrieves a list of all toxic product names present in a specific warehouse.
 * @param warehouse The warehouse to check.
 * @return A list of toxic product names.
 */
 class InventoryManager {
public InventoryManager() {
    }
    public List<String> getToxicProductsInWarehouse(Warehouse warehouse) {
        List<String> toxicProducts = new ArrayList<>();
        for (Product product : warehouse.getProducts()) {
            if (product.isToxic()) {
                toxicProducts.add(product.getName());
            }
        }
        return toxicProducts;
    }

    /**
     * Retrieves a set of unique suppliers whose products are stored in a specific warehouse.
     * @param warehouse The warehouse to check.
     * @return A set of unique suppliers.
     */
    public Set<String> getUniqueSuppliersInWarehouse(Warehouse warehouse) {
        Set<String> suppliers = new HashSet<>();
        for (Product product : warehouse.getProducts()) {
            suppliers.add(product.getSupplier().getName());
        }
        return suppliers;
    }

    /**
     * Counts the total volume of products supplied by a specific supplier.
     * @param supplier The supplier to count.
     * @return The total volume.
     */
    public int countVolumeBySupplier(Supplier supplier) {
        int totalVolume = 0;
        for (Warehouse warehouse : getCompany().getWarehouses()) {
            for (Product product : warehouse.getProducts()) {
                if (product.getSupplier().getName().equalsIgnoreCase(supplier.getName())) {
                    totalVolume += product.getVolume();
                }
            }
        }
        return totalVolume;
    }

    /**
     * Verifies if a specific product exists in a warehouse.
     * @param warehouse The warehouse to check.
     * @param product The product to verify.
     * @return True if the product exists in the warehouse, false otherwise.
     */
    public boolean containsProduct(Warehouse warehouse, Product product) {
        for (Product p : warehouse.getProducts()) {
            if (p.getName().equalsIgnoreCase(product.getName()) &&
                p.getSupplier().equalsIgnoreCase(product.getSupplier()) &&
                p.isToxic() == product.isToxic()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finds all locations (warehouses) where a specific product is stored.
     * @param company The company to check.
     * @param product The product to find.
     * @return A list of warehouses containing the product.
     */
    public List<Warehouse> findProductLocations(Company company, Product product) {
        List<Warehouse> locations = new ArrayList<>();
        for (Warehouse warehouse : company.getWarehouses()) {
            if (containsProduct(warehouse, product)) {
                locations.add(warehouse);
            }
        }
        return locations;
    }
}
/*=== COMPILE LOG ===
2025-06-29 17:41:06
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:6: 错误: 找不到符号
    Supplier getSupplier();
    ^
  符号:   类 Supplier
  位置: 接口 Product
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:43: 错误: 找不到符号
    public Set<String> getUniqueSuppliersInWarehouse(Warehouse warehouse) {
           ^
  符号:   类 Set
  位置: 类 InventoryManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:56: 错误: 找不到符号
    public int countVolumeBySupplier(Supplier supplier) {
                                     ^
  符号:   类 Supplier
  位置: 类 InventoryManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:44: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
        ^
  符号:   类 Set
  位置: 类 InventoryManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:44: 错误: 找不到符号
        Set<String> suppliers = new HashSet<>();
                                    ^
  符号:   类 HashSet
  位置: 类 InventoryManager
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\R143_CompanyWarehouses_sample6\src\FJC.java:58: 错误: 找不到符号
        for (Warehouse warehouse : getCompany().getWarehouses()) {
                                   ^
  符号:   方法 getCompany()
  位置: 类 InventoryManager
6 个错误
=== END COMPILE LOG ===*/
