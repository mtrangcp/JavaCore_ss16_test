import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        IRepository<Product> productRepository = new ProductRepository();

        productRepository.add(new ElectronicProduct("PR001", "Nồi cơm điện", 5000000, 15));
        productRepository.add(new ElectronicProduct("PR002", "Máy lọc nước", 2000000, 3));
        productRepository.add(new FoodProduct("PR003", "Kẹo bạc hà", 20000, 1));
        productRepository.add(new FoodProduct("PR004", "Bánh rán", 15000, 0));

        // 1.Hiển thị toàn bộ danh sách sản phẩm
        for (Product product : productRepository.findAll()) {
            product.displayInfo();
            System.out.println("Thành tiền: " + product.calculateFinalPrice() + "\n");
        }

        // 2. Tìm sản phẩm theo id và hiển thị kết quả

        Scanner sc  = new Scanner(System.in);
        System.out.println("Nhap id can tim: ");
        String inputId = sc.nextLine();
        Product product = productRepository.findById(inputId);
        if  (product != null) {
            product.displayInfo();
        }else{
            System.out.println("Khoong tìm thấy kết quả!");
        }

        // 3. Sắp xếp danh sách theo giá tăng dần (dùng Collections.sort hoặc Comparator)

        System.out.println("DS giá tăng dần:  ");
        Collections.sort(productRepository.findAll(), (a, b) -> a.getPrice() > b.getPrice() ? 1 : -1);
        for (Product product1 : productRepository.findAll()) {
            product1.displayInfo();
        }

        // 4. Thống kê số lượng sản phẩm theo từng loại (Electronic, Food)
        //Trả về kết quả dạng Map<String, Integer>
        Map<String, Integer> map = new HashMap<>();
        for (Product product2 : productRepository.findAll()) {
            if (map.containsKey(product2.getId())) {
                map.put(product2.getId(), map.get(product2.getId()) + 1);
            }
        }
        for (Product product2 : productRepository.findAll()) {
            if ( product2.getClass() == ElectronicProduct.class ) {
                if (map.containsKey("Electronic")) {
                    map.put("Electronic", map.get("Electronic") + 1);
                }else {

                    map.put("Electronic", 1);
                }
            }else{
                if (map.containsKey("Food")) {
                    map.put("Food", map.get("Food") + 1);
                }else {

                    map.put("Food", 1);
                }
            }
        }

        System.out.println("Thống kê: ");
        for(Map.Entry<String, Integer> entry: map.entrySet()){
            String key = entry.getKey();
            int val = entry.getValue();

            System.out.println("Loại: "+ key + " - "    + val + " sản phẩm");
        }

    }
}