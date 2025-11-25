import java.util.*;
import service.serviceimpl;
import model.Cars;
public class Main {
    public static void main(String[] args) throws Exception {
        serviceimpl service = new serviceimpl();
    Scanner in=new Scanner(System.in);
    while(true) {
        System.out.println("Select one of the following options:");
        System.out.println("1. Add Car\n2. Update Car\n3. Delete Car\n4. Get one car \n5. Get all cars\n6. Exit");
        int choice = in.nextInt();
        if (choice == 1) {
            System.out.println("Enter the car name:");
            String name = in.next();
            System.out.println("Enter the car price:");
            try{
                double price = in.nextDouble();
                service.insertdata(name, price);
                System.out.println("Car added successfully!");
            }
            catch(Exception e){
                System.out.println("Invalid input!");
                in.nextLine();
            }

        } else if (choice == 2) {
            try{
                System.out.println("Enter the car id:");
                int id = in.nextInt();
                System.out.println("Enter the car name:");
                String name = in.next();
                System.out.println("Enter the car price:");
                double price = in.nextDouble();
                service.updatecar(id, name, price);
                System.out.println("Car updated successfully!");
            }
            catch(Exception e){
                System.out.println("Invalid input!");
                in.nextLine();
            }
        } else if (choice == 3) {
            try{
                System.out.println("Enter the car id:");
                int id = in.nextInt();
                service.deletedata(id);
                System.out.println("Car deleted successfully!");
            }
            catch(Exception e){
                System.out.println("Invalid input!");
                in.nextLine();
            }

        } else if (choice == 4) {
            try{
                System.out.println("Enter the car id:");
                int id = in.nextInt();
                Cars c = service.getc(id);
                System.out.println(c.getid() + " " + c.getname() + " " + c.getprice());
            }
            catch(Exception e){
                System.out.println("Invalid input!");
                in.nextLine();
            }

        } else if (choice == 5) {
            List<Cars> ls = service.getcars();
            for (Cars c : ls) {
                System.out.println(c.getid() + " " + c.getname() + " " + c.getprice());
            }
        } else {
            break;
        }
    }

    }
}