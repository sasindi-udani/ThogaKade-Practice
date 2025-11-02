
import db.DBConnection;
import model.Book;

import java.sql.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

//        A a = new B();
//        a.call();

        Starter.main(args);
//        try {
////            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "1234");
////            Connection connection2 = DriverManager.getConnection("jdbc:mysql://localhost:3306/lms", "root", "1234");
//
//
//            Connection connection = DBConnection.getInstance().getConnection();
//            Connection connection2 = DBConnection.getInstance().getConnection();
//
//            System.out.println(connection);
//            System.out.println(connection2);
//
//            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM book");
//
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            System.out.println(resultSet);
//
//            ArrayList<Book> bookArrayList = new ArrayList<>();
//
//            while (resultSet.next()) {
//                //System.out.println(resultSet.getString("book_name"));
//                bookArrayList.add(new Book(resultSet.getInt(1),resultSet.getString(2),resultSet.getString(3)));
//            }
//
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }


//        try {
//            Connection connection = DBConnection.getInstance().getConnection();
//
//            PreparedStatement pSTM = connection.prepareStatement("INSERT INTO book VALUES(?,?,?)");
//
//            pSTM.setInt(1,16);
//            pSTM.setString(2,"Test Book Name");
//            pSTM.setString(3,"Test Author");
//
//            int i = pSTM.executeUpdate();
//
//            System.out.println(i);
//
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }


    }
}

//
//class A {
//    {
//        System.out.println("Test");
//    }
//    public void call(){
//        System.out.println("A");
//    }
//}
//
//class B extends A{
////    @Override
////    public void call() {
////        System.out.println("B");
////        run();
////    }
//
//
//    private void run(){
//        System.out.println("RUN");
//    }
//}