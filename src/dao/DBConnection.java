package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
  private static final String URL="jdbc:mysql://localhost:3306/emsdb";
  private static final String USER="root";
  private static final String PASSWORD="1418";

  public static Connection getConnection(){
      Connection connection= null;
      try{
          Class.forName("com.mysql.cj.jdbc.Driver");
          connection=DriverManager.getConnection(URL,USER,PASSWORD);
          System.out.println("DB Connected Successfully!");

      }
      catch(ClassNotFoundException e){
          System.out.println("JDBC Driver not found:"+e.getMessage());
      }
      catch(SQLException e){
          System.out.println("DBConnection failed:"+e.getMessage());
      }
      return connection;
  }
}
