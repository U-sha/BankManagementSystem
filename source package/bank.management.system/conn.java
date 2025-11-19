//package bank.management.system;
import java.sql.*;
public class conn {
     public Connection c;
     public Statement s; //step3.I..statement declaration
     public conn(){ //constructor
        //try & catch lagana pdega cuz mysql is external entity and it may throw exception

      try{
        //step1:register the driver
        Class.forName("com.mysql.cj.jdbc.Driver");
         //step2:create the connection
         c = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/bankmanagementsystem", "root", "Usha@1234");
         s=c.createStatement();//step3..II..create statement object
         System.out.println("✅ Database connected successfully!");
      }catch(Exception e){
        // 
        e.printStackTrace();
      }
     }
}
