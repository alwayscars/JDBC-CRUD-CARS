package dao;
import java.sql.*;
import java.util.*;
import db.dbconnection;
import model.Cars;
public class daoimpl{
    public void insert(Cars c) throws Exception{
        String query="Insert into Cars(name, price) values(?,?)";
        try(Connection con=dbconnection.getcon();
            PreparedStatement pst=con.prepareStatement(query)
        ){
            pst.setString(1,c.getname());
            pst.setDouble(2,c.getprice());
            pst.executeUpdate();
        }
    }
    public void update(int id,String name,double price) throws Exception{
        String query="Update Cars set name=?, price=? where id=?";
        try(Connection con=dbconnection.getcon();
            PreparedStatement pst=con.prepareStatement(query);
        ){
            pst.setString(1,name);
            pst.setDouble(2,price);
            pst.setInt(3,id);
            pst.executeUpdate();
        }
    }
    public List<Cars> getall()throws Exception{
        String query="Select * from Cars";
        try(Connection con=dbconnection.getcon();
            PreparedStatement pst=con.prepareStatement(query))
        {
            ResultSet rs=pst.executeQuery();
            List<Cars> list=new ArrayList<>();
            while(rs.next()){
                list.add(new Cars(rs.getInt(1),rs.getString(2),rs.getDouble(3)));
            }
            return list;
        }
    }

    public Cars get(int id) throws Exception{
        String query="Select * from Cars where id=?";
        try(Connection con=dbconnection.getcon();
        PreparedStatement pst=con.prepareStatement(query))
        {
            pst.setInt(1,id);
         ResultSet rs=pst.executeQuery();
         rs.next();
         return new Cars(rs.getInt(1),rs.getString(2),rs.getDouble(3));
        }
    }

    public void Delete(int id) throws Exception{
        String query="Delete from Cars  where id=?";
        try(Connection con=dbconnection.getcon();
            PreparedStatement pst=con.prepareStatement(query)){
            pst.setInt(1,id);
            pst.executeUpdate();
        }

    }




}
