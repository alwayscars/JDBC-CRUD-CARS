package model;

public class Cars{
    private int id;
    private String name;
    private double price;
    public Cars(int id,String name,double price){
         this.id=id;
         this.name=name;
         this.price=price;
    }
    public String getname(){
        return name;
    }
    public double getprice(){
        return price;
    }
    public int getid(){
        return id;
    }
}
