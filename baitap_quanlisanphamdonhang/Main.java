package baitap_quanlisanphamdonhang;

import java.util.*;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>();

        Map<String, Order> orders = new HashMap<>();

        int choice;

        do{
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    try{
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập giá: ");
                        double price = Double.parseDouble(sc.nextLine());
                        Product p = new Product(id, name, price);
                        productList.add(p);
                        System.out.println("Thêm thành công!");
                    }catch (InvalidPriceException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    try{
                        System.out.print("Nhập ID cần xóa: ");
                        int idDelete = Integer.parseInt(sc.nextLine());
                        boolean found = false;
                        Iterator<Product> iterator = productList.iterator();
                        while(iterator.hasNext()){
                            Product p = iterator.next();
                            if(p.getId() == idDelete){
                                iterator.remove();
                                found = true;
                                System.out.println("Xóa thành công!");
                                break;
                            }
                        }
                        if(!found){
                            throw new ProductNotFoundException("Không tìm thấy sản phẩm!");
                        }
                    }catch (ProductNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    if(productList.isEmpty()){
                        System.out.println("Danh sách rỗng!");
                    }else{
                        for(Product p : productList){
                            System.out.println(p);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã đơn hàng: ");
                    String code = sc.nextLine();
                    System.out.print("Nhập order ID: ");
                    int orderId = Integer.parseInt(sc.nextLine());
                    Order order = new Order(orderId);
                    orders.put(code, order);
                    System.out.println("Tạo đơn hàng thành công!");
                    break;
                case 5:
                    try{
                        System.out.print("Nhập mã đơn hàng: ");
                        String orderCode = sc.nextLine();
                        Order foundOrder = orders.get(orderCode);
                        if(foundOrder == null){
                            throw new OrderNotFoundException("Đơn hàng không tồn tại!");
                        }
                        System.out.print("Nhập ID sản phẩm: ");
                        int productId = Integer.parseInt(sc.nextLine());
                        Product foundProduct = null;
                        for(Product p : productList){
                            if(p.getId() == productId){
                                foundProduct = p;
                                break;
                            }
                        }
                        if(foundProduct == null){
                            throw new ProductNotFoundException("Không tìm thấy sản phẩm!");
                        }
                        foundOrder.addProduct(foundProduct);
                        System.out.println("Thêm sản phẩm vào đơn thành công!");
                    }catch (OrderNotFoundException e){
                        System.out.println(e.getMessage());
                    }catch (ProductNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    if(orders.isEmpty()){
                        System.out.println("Chưa có đơn hàng!");
                    }else{
                        for(String key : orders.keySet()){
                            System.out.println("\nMã đơn: " + key);
                            System.out.println(orders.get(key));
                        }
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while(choice != 0);
    }
}
