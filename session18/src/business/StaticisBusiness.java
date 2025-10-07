package business;

import entity.StatictisProduct;
import util.database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StaticisBusiness {
    public static List<StatictisProduct> getStatictisProduct() {
        Connection conn = null;
        CallableStatement callST= null;
        List<StatictisProduct> statictisProductList= null;
        try {
            conn= database.openConnection();
            callST= conn.prepareCall("{call statistic_product_by_catalog}");
            ResultSet rs= callST.executeQuery();
            statictisProductList = new ArrayList<>();
            while (rs.next()) {
                StatictisProduct statictisProduct= new StatictisProduct();
                statictisProduct.setCatalog(rs.getString("product_catalog"));
                statictisProduct.setCntProduct(rs.getInt("quantity"));
                statictisProductList.add(statictisProduct);
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            database.closeConnection(conn,callST);
        }return statictisProductList;
    }
}
