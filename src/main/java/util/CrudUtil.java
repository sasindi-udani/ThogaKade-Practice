package util;

import db.DBConnection;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CrudUtil {
    public static <T> T execute(String sql,Object... args) throws SQLException {
        PreparedStatement psTM = DBConnection.getInstance().getConnection().prepareStatement(sql);
        for (int i = 0; i < args.length; i++) {
            psTM.setObject((i+1),args[i]);
        }

        if (sql.startsWith("SELECT") || sql.startsWith("select")){
            return (T) psTM.executeQuery();
        }

       return (T) (Boolean) (psTM.executeUpdate()>0);

    }

//    public static void addNumbers(Integer... numbers){
//        Integer ttl=0;
//        for (int i = 0; i < numbers.length; i++) {
//            ttl+=numbers[i];
//        }
//
//        System.out.println(ttl);
//    }
//
//    public static void main(String[] args) {
//        addNumbers(10,20,30,40,50,60,7,0,8,0,9,0,5,3,4,6,4,6,4,6,6,56,485,8595465,654);
//    }


}
