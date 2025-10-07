package entity;

import business.ProductBusiness;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Product {
    private int productId;
    private String productName;
    private float productPrice;
    private String productTitle;
    private Date created;
    private String catalog;
    private boolean status;

    public Product() {
    }

    public Product(int productId, String productName, float productPrice, String productTitle, Date created, String catalog, boolean status) {
        this.productId= productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.created = created;
        this.catalog = catalog;
        this.status = status;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getCatalog() {
        return catalog;
    }

    public void setCatalog(String catalog) {
        this.catalog = catalog;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    public void inputData(Scanner scanner){
        this.productName= inpuDataName(scanner);
        System.out.println("Nhap vao gia san pham");
        this.productPrice= Float.parseFloat(scanner.nextLine());
        System.out.println("Nhap vao tieu de san pham");
        this.productTitle= scanner.nextLine();
        System.out.println("Nhap vao ngay tao san pham");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.created= sdf.parse(scanner.nextLine());
        }catch (Exception e){
            e.printStackTrace();
        }
        System.out.println("Nhap vao danh muc san pham");
        this.catalog= scanner.nextLine();
    }
    public String inpuDataName(Scanner scanner){
        System.out.println("Nhap vao ten san pham");
        do {
            String inputName= scanner.nextLine();
            if (!ProductBusiness.isExist(inputName)){
                return inputName;
            }else{
                System.err.println("Ten bi trung vui long nhap lai");
            }
        }while (true)   ;
        }

    @Override
    public String toString() {
        return String.format("Ma SP: %d - Ten SP: %s - Gia: %.0f\nTIeu de: %s - Ngay tao: %s - Danh muc: %s - Trang thai:%s",
                this.productId, this.productName,this.productPrice, this.productTitle,this.created,this.catalog,this.status?"Hoat dong":"Khong hoat dong");
    }
}
