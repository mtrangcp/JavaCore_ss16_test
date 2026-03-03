import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductRepository implements IRepository<Product> {
    List<Product> listProduct = new ArrayList<>();

    @Override
    public boolean add(Product item) {
        if (listProduct.add(item)){
            System.out.println("Thêm thành công!");
            return true;
        }
        return false;
    }

    @Override
    public boolean removeById(String id) {
        Map<String,Product> mapProduct = new HashMap<>((Map) listProduct);
        Product product = mapProduct.get(id);

        if (listProduct.remove(product)){
            System.out.println("Xóa thành công!");
            return true;
        }
        return false;
    }

    @Override
    public Product findById(String id) {
        Map<String, Product> mapProduct = listProduct.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        return mapProduct.get(id);
    }

    @Override
    public List<Product> findAll() {
        return listProduct;
    }
}
