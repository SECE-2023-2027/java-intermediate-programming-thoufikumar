import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        try(Scanner sc=new Scanner(System.in)){
            System.out.println("=== Vehicle Polymorphic Dispatch Engine ===");
            System.out.println("1. Car");
            System.out.println("2. Motorcycle");
            System.out.print("Enter your choice: ");

            int choice=sc.nextInt();

            Vehicle vehicle=switch(choice){
                case 1 -> new Car();
                case 2 -> new Motorcycle();
                default -> new Vehicle();
            };

            System.out.println("Output: "+vehicle.startEngine());
        }
    }
}

class Vehicle{
    public String startEngine(){
        return "Vehicle engine started";
    }
}

class Car extends Vehicle{
    @Override
    public String startEngine(){
        return "Car engine roars";
    }
}

class Motorcycle extends Vehicle{
    @Override
    public String startEngine(){
        return "Motorcycle engine revs";
    }
}