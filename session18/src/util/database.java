package util;

import java.sql.*;

public class database {
        private static final String Driver= "com.mysql.cj.jdbc.Driver";
        private static final String URL="jdbc:mysql://localhost:3306/products";
        private static final String USER="root";
        private static final String PASSWORD="16122002";
        public static Connection openConnection(){
            Connection conn= null;
            try {
                Class.forName(Driver);
                conn = DriverManager.getConnection(URL,USER,PASSWORD);
            }catch (Exception e){
                System.out.println("Loi khi ket noi");
                e.printStackTrace();
            }
            return conn;
        }
        public static void closeConnection(Connection conn , CallableStatement callSt){
            if (conn != null){
                try {
                    conn.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (callSt != null){
                try {
                    callSt.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }

