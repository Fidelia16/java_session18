package presentation;

import business.ProductBusiness;
import business.StaticisBusiness;
import entity.Product;
import entity.StatictisProduct;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("""
                    ****************Product Managemnet******************
                    1. Danh sach san pham
                    2. Them moi san pham
                    3. Cap nhat san pham
                    4. Xoa san pham
                    5. Tim kiem san pham theo ten san pham
                    6. Sap xep san pham theo gia tang dan
                    7. Thong ke so luong san pham theo danh muc
                    8. Thoat
                    Lua chon cua ban:
                    """);
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    disPlayProducts();
                    break;
                case 2:
                    createProduct(scanner);
                    break;
                case 3:
                    updateProduct(scanner);
                    break;
                case 4:
                    deleteProduct(scanner);
                    break;
                case 5:
                    findProductByName(scanner);
                    break;
                case 6:
                    sortPruductASC();
                    break;
                case 7:
                    statictis();
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("Vui long nhap tu 1-8");
            }
        }
        while (true);
    }

    public static void disPlayProducts() {
        List<Product> listProducts = ProductBusiness.findAllProducts();
        listProducts.forEach(System.out::println);
    }

    public static void createProduct(Scanner scanner) {
        Product product = new Product();
        product.inputData(scanner);
        boolean rs = ProductBusiness.createProduct(product);
        if (rs) {
            System.out.println("Them moi thanh cong");
        } else {
            System.out.println("Co loi trong qua trinh xu ly");
        }
    }

    public static void updateProduct(Scanner scanner) {
        System.out.println("Nhap vao ma SP cap nhat");
        int productId = Integer.parseInt(scanner.nextLine());
        Product productUpdate = ProductBusiness.findProductId(productId);
        if (productUpdate == null) {
            System.err.println("Ma san pham khong ton tai");
            return;
        }
        boolean isExit= true;
        do {
            System.out.println("""
                    1. Cap nhat ten SP
                    2. Cap nhat gia SP
                    3. Cap nhat ngay tao
                    4. Cap nhat tieu de SP
                    5. Cap nhat danh muc SP
                    6. Cap nhat trang thai SP
                    7. Thoat
                    """);
            System.out.print("Lua chon cua ban");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhap ten moi SP");
                    productUpdate.setProductName(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Nhap gia moi SP");
                    productUpdate.setProductPrice(Float.parseFloat(scanner.nextLine()));
                    break;
                case 3:
                    System.out.println("Nhap ngay tao moi SP");
                    SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
                    try {
                        productUpdate.setCreated(sdf.parse(scanner.nextLine()));
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    break;
                case 4:
                    System.out.println("Nhap tieu de moi SP");
                    productUpdate.setProductTitle(scanner.nextLine());
                    break;
                case 5:
                    System.out.println("Nhap danh muc moi SP");
                    productUpdate.setCatalog(scanner.nextLine());
                    break;
                case 6:
                    System.out.println("Nhap trang thai SP");
                    productUpdate.setStatus(Boolean.parseBoolean(scanner.nextLine()));
                    break;
                case 7:
                    isExit= false;
                default:
                    System.out.println("Vui long nhap tu 1-7");
            }
        } while (isExit);
        boolean rs = ProductBusiness.updateProduct(productUpdate);
        if (rs){
            System.out.println("Cap nhat thanh cong");
        }else {
            System.out.println("Co loi xay ra");
        }
    }
    public static void deleteProduct(Scanner scanner){
        System.out.println("Nhap vao ma SP can xoa");
        int productId = Integer.parseInt(scanner.nextLine());
        Product product = ProductBusiness.findProductId(productId);
        if (product == null) {
            System.out.println("Ma san pham khong ton tai");
            return;
        }
        boolean rs= ProductBusiness.deleteProduct(productId);
        if (rs) {
            System.out.println("Xoa san pham thanh cong");
        }else
            System.out.println("Co loi xay ra");
    }
    public static void findProductByName(Scanner scanner){
        System.out.println("Nhap vao ten SP can tim");
        String productName = scanner.nextLine();
        List<Product> listProducts = ProductBusiness.findProductByName(productName);
        listProducts.forEach(System.out::println);
    }
    public static void sortPruductASC(){
        List<Product> listProducts = ProductBusiness.findAllProducts();
        listProducts.stream().sorted(Comparator.comparing(Product::getProductPrice)).forEach(System.out::println);
    }
    public static void statictis(){
        List<StatictisProduct> statictisProductList= StaticisBusiness.getStatictisProduct();
        statictisProductList.forEach(System.out::println);
    }
}
