package service;
import model.Cars;
import dao.daoimpl;
import java.util.*;
public class serviceimpl {
    daoimpl dao=new daoimpl();
    public void insertdata(String name,double price) throws Exception{
        dao.insert(new Cars(0,name,price));
    }
    public void deletedata(int id) throws Exception{
        dao.Delete(id);
    }
    public List<Cars> getcars() throws Exception{
        return dao.getall();
    }
    public Cars getc(int id) throws Exception{
        return dao.get(id);
    }
    public void updatecar(int id,String name,double price) throws Exception{
        dao.update(id,name,price);
    }

}
