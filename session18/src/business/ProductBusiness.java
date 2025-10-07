package business;

import entity.Product;
import util.database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ProductBusiness {
    public static List<Product> findAllProducts(){
        Connection conn= null;
        CallableStatement callSt = null;
        List<Product> listProducts= null;
        try {
            conn= database.openConnection();
            callSt= conn.prepareCall("{call find_all_product} ");
            ResultSet rs = callSt.executeQuery();
            listProducts= new ArrayList<Product>();
            while (rs.next()){
                Product product= new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setCreated(rs.getDate("product_created"));
                product.setCatalog(rs.getString("product_catalog"));
                product.setStatus(rs.getBoolean("product_status"));
                listProducts.add(product);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn, callSt);
        }
        return listProducts;
    }
    public static boolean isExist(String productName){
        Connection conn = null;
        CallableStatement callST = null;
        boolean exist= false;
        try {
            conn= database.openConnection();
            callST= conn.prepareCall("{call is_exist_product_name(?,?)}");
            callST.setString(1,productName);
            callST.registerOutParameter(2, Types.INTEGER);
            callST.execute();
            int countProduct = callST.getInt(2);
            if (countProduct>0){
                return exist= true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callST);
        }return exist;

    }
    public static boolean createProduct(Product product){
        Connection conn = null;
        CallableStatement callST= null;
        try {
            conn= database.openConnection();
            callST= conn.prepareCall("{call create_product(?,?,?,?,?)}");
            callST.setString(1,product.getProductName());
            callST.setFloat(2,product.getProductPrice());
            callST.setString(3,product.getProductTitle());
            callST.setDate(4, new java.sql.Date(product.getCreated().getTime()));
            callST.setString(5,product.getCatalog());
            callST.executeUpdate();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callST);
        }return false;
    }
    public static Product findProductId(int productId){
        Connection conn = null;
        CallableStatement callSt = null;
        Product product= null;
        try {
            conn = database.openConnection();
            callSt = conn.prepareCall("{call find_product_by_id(?)}");
            callSt.setInt(1, productId);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()){
                product= new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setCreated(rs.getDate("product_created"));
                product.setCatalog(rs.getString("product_catalog"));
                product.setStatus(rs.getBoolean("product_status"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn, callSt);
        }return product;
    }
    public static boolean updateProduct(Product product){
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn= database.openConnection();
            callSt= conn.prepareCall("{call update_product(?,?,?,?,?,?,?)}");
            callSt.setInt(1,product.getProductId());
            callSt.setString(2,product.getProductName());
            callSt.setFloat(3,product.getProductPrice());
            callSt.setString(4,product.getProductTitle());
            callSt.setDate(5,new java.sql.Date(product.getCreated().getTime()));
            callSt.setString(6,product.getCatalog());
            callSt.setBoolean(7,product.getStatus());
            callSt.executeUpdate();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callSt);
        }return false;
    }
    public static boolean deleteProduct(int productId){
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn= database.openConnection();
            callSt = conn.prepareCall("{call delete_product(?)}");
            callSt.setInt(1,productId);
            callSt.executeUpdate();
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callSt);
        }return false;
    }
    public static List<Product> findProductByName(String productName){
        Connection conn = null;
        CallableStatement callSt = null;
        Product product= null;
        List<Product> products= new ArrayList<Product>();
        try {
            conn= database.openConnection();
            callSt = conn.prepareCall("{call find_product_by_name(?)}");
            callSt.setString(1,productName);
            ResultSet rs = callSt.executeQuery();
            while (rs.next()){
                product= new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setCreated(rs.getDate("product_created"));
                product.setCatalog(rs.getString("product_catalog"));
                product.setStatus(rs.getBoolean("product_status"));
                products.add(product);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callSt);
        }return products;
    }
}
