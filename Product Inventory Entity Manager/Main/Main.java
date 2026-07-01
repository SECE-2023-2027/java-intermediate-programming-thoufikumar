import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("=== Product Inventory Entity Manager ===");

            System.out.print("Enter Product ID: ");
            String id=sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Product Price: ");
            double price=sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int stock=sc.nextInt();

            Product p=new Product(id,name,price,stock);

            System.out.print("Enter Discount Percentage: ");
            double discount=sc.nextDouble();

            p.applyDiscount(discount);

            System.out.println("\nUpdated Product Details");
            System.out.println("Product ID: "+p.getProductId());
            System.out.println("Product Name: "+p.getProductName());
            System.out.println("Price: "+p.getPrice());
            System.out.println("Stock Quantity: "+p.getStockQuantity());
        }
    }
}

class Product{
    private String productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(String productId,String productName,double price,int stockQuantity){
        this.productId=productId;
        this.productName=productName;
        this.price=price<0?0.0:price;
        this.stockQuantity=stockQuantity<0?0:stockQuantity;
    }

    public String getProductId(){
        return productId;
    }

    public void setProductId(String productId){
        this.productId=productId;
    }

    public String getProductName(){
        return productName;
    }

    public void setProductName(String productName){
        this.productName=productName;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        this.price=price<0?0.0:price;
    }

    public int getStockQuantity(){
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity){
        this.stockQuantity=stockQuantity<0?0:stockQuantity;
    }

    public void applyDiscount(double percentage){
        price=price-(price*percentage/100);
    }
}