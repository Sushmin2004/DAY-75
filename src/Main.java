import java.sql.*;
import java.util.concurrent.Callable;

import static javax.swing.UIManager.getInt;
import static javax.swing.UIManager.getString;

public class Main {
    public static void main(String[] args) throws  Exception {
//        databaseRead();
//        databaseInsertHard();
//        databaseInsertString();
//        databasePrepredStatement();
//        databaseDelete();
//        databaseUpdate();
//        databaseStoredProcedure();
//        databaseStoredProcedureParamater();
//        databaseStoredProcedureOutParamater();
//        databaseCommit();
//        databaseBatch();
    databaseRollback();
    }
    public static  void databaseRead() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";
        String query = "SELECT * FROM employee";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()) {
            System.out.println("ID is " + rs.getInt(1));
            System.out.println("Name is " + rs.getString(2));
            System.out.println("Salary is " + rs.getInt(3));
        }
        con.close();
    }

    public static  void databaseInsertHard() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";
        String query = "INSERT INTO employee VALUES(4,'POTTER',58600)";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        int row = st.executeUpdate(query);

        System.out.println("Number of row afttected " + row);

        con.close();
    }

    public static  void databaseInsertString() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        int id = 5;
        String name = "ARYA";
        int salary = 497000;
        String query = "INSERT INTO employee VALUES(" + id + ",'" + name + "'," + salary +");";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        int row = st.executeUpdate(query);

        System.out.println("Number of row afttected " + row);

        con.close();
    }

    public static void databasePrepredStatement() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        int id = 6;
        String name = "SNOW";
        int salary = 678000;

        String query = "INSERT INTO employee VALUES(?,?,?)";

        Connection con = DriverManager.getConnection(url,userName,password);
        PreparedStatement pt = con.prepareStatement(query);

        pt.setInt(1,id);
        pt.setString(2,name);
        pt.setInt(3,salary);

        int row = pt.executeUpdate();

        System.out.println("Number of row afttected " + row);

        con.close();
    }

    public static  void databaseDelete() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";
        String query = "DELETE FROM employee WHERE emp_id = 4";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        int row = st.executeUpdate(query);

        System.out.println("Number of row afttected " + row);

        con.close();
    }

    public static  void databaseUpdate() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";
        String query = "UPDATE employee SET salary = 23400 WHERE emp_id = 2";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        int row = st.executeUpdate(query);

        System.out.println("Number of row afttected " + row);

        con.close();
    }

    public static  void databaseStoredProcedure() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        Connection con = DriverManager.getConnection(url,userName,password);
        CallableStatement cst = con.prepareCall("{call GetEmp()}");
        ResultSet rs = cst.executeQuery();

        while(rs.next()) {
            System.out.println("ID is " + rs.getInt(1));
            System.out.println("Name is " + rs.getString(2));
            System.out.println("Salary is " + rs.getInt(3));
        }

        con.close();
    }

    public static  void databaseStoredProcedureParamater() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        int id = 2;
        Connection con = DriverManager.getConnection(url,userName,password);
        CallableStatement cst = con.prepareCall("{call GetEmpById(?)}");
        cst.setInt(1,id);
        ResultSet rs = cst.executeQuery();

        while(rs.next()) {
            System.out.println("ID is " + rs.getInt(1));
            System.out.println("Name is " + rs.getString(2));
            System.out.println("Salary is " + rs.getInt(3));
        }

        con.close();
    }

    public static  void databaseStoredProcedureOutParamater() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        int id = 2;
        Connection con = DriverManager.getConnection(url,userName,password);
        CallableStatement cst = con.prepareCall("{call GetNameById(?,?)}");
        cst.setInt(1,id);
        cst.registerOutParameter(2,Types.VARCHAR);
        ResultSet rs = cst.executeQuery();

        cst.executeQuery();
        System.out.println(cst.getString(2));

        con.close();
    }



    public static  void databaseCommit() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        String query1 = "update employee set salary = 500000 where emp_id=1";
        String query2 = "update employee set salary = 500000 where emp_id=2";

        Connection con = DriverManager.getConnection(url,userName,password);
        con.setAutoCommit(false);
        Statement st = con.createStatement();
        int rows1 = st.executeUpdate(query1);
        System.out.println("Rows affected " + rows1);

        int rows2 = st.executeUpdate(query2);
        System.out.println("Rows affected " + rows2);

        if(rows1>0 && rows2>0)
            con.commit();
        con.close();
    }

    public static  void databaseBatch() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        String query1 = "update employee set salary = 800000 where emp_id=1";
        String query2 = "update employee set salary = 800000 where emp_id=2";
        String query3 = "update employee set salary = 800000 where emp_id=3";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        st.addBatch(query1);
        st.addBatch(query2);
        st.addBatch(query3);

        int[] res = st.executeBatch();
        for(int i : res){
            System.out.println("Row affected " + i);
        }

        con.close();
    }

    public static  void databaseRollback() throws  Exception{
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String userName = "root";
        String password = "Sushmin@2004";

        String query1 = "update employee set salary = 700000 where emp_id=1";
        String query2 = "update employee set salary = 700000 where emp_id=2";
        String query3 = "update employee set salary = 700000 where emp_id=3";

        Connection con = DriverManager.getConnection(url,userName,password);
        Statement st = con.createStatement();
        con.setAutoCommit(false);
        st.addBatch(query1);
        st.addBatch(query2);
        st.addBatch(query3);

        int[] res = st.executeBatch();
        for(int i : res){
            if(i>0)
                continue;
            else
                con.rollback();
        }
        con.commit();

        con.close();
    }
}