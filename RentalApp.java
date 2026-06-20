
import java.io.*;
import java.util.*;

public class RentalApp {

    public static void main(String[] args) {

        String filePath = "CustomerDetails.txt";
        BufferedReader br = null; 

         Scanner in = new Scanner(System.in);
       try{

        br = new BufferedReader(new FileReader(filePath)); //read the file
        String data;
        data = br.readLine(); //read the first line of data

        while(data != null ){ //continue as long as data is not null
            StringTokenizer token = new StringTokenizer(data, ",");
            String name = token.nextToken();
            String ic = token.nextToken();
            String address = token.nextToken();
            String NoPhone = token.nextToken();
            
            System.out.println("Welcome to the GoEasy Rentals , " + name + "!");
            System.out.println("-----------------------------");
            
            double gTotal = 0.0;
            
           while(true) {
                System.out.print("Please select a vehicle type to rent (Car/Bike) or type 'exit' to quit:");
                String choice = in.nextLine();

                       
                if (choice.equalsIgnoreCase("exit")) {
                    System.out.println("Thank you for using GoEasy Rentals. Goodbye!");
                    br.close();
                    return; // Exit the loop and program
                    
                } else if (!choice.equalsIgnoreCase("Car") && !choice.equalsIgnoreCase("Bike")) {
                    System.out.println("Invalid vehicle type. Please try again.");
                    continue; // Prompt again for valid input
                }


                 Vehicle vehicle = null;// initialize vehicle variable

               if (choice.equalsIgnoreCase("Car")) {

                System.out.print("Enter the brand (Toyota / Proton) :");
                String brand = in.nextLine();

                System.out.print("Enter the color :");
                String color = in.nextLine();

                System.out.print("Enter the number of day :");
                int day = in.nextInt();
                in.nextLine(); // consume newline

                System.out.print("Enter the cc :");
                int cc = in.nextInt();
                in.nextLine(); // consume newline

                System.out.print("Enter the drive train (AWD),(FWD),(RWD):");
                String driveTrain = in.nextLine();

                System.out.print("Enter the number of seats 2/4:");
                int seat = in.nextInt();
                in.nextLine(); // consume newline
                vehicle = new Car(driveTrain, seat, brand, color , day, cc);

              } else if (choice.equalsIgnoreCase("Bike")) {

                System.out.print("Enter the brand:");
                String brand = in.nextLine();

                System.out.print("Enter the color:");
                String color = in.nextLine();

                System.out.print("Enter the number of day:");
                int day = in.nextInt();
                in.nextLine(); 

                System.out.print("Enter the cc:");
                int cc = in.nextInt();
                in.nextLine(); 

                System.out.print("Enter the engine type (Electric/Petrol):");
                String engineType = in.nextLine();

                System.out.print("Enter the transmission (5/6):");
                String transmission = in.nextLine();

                vehicle = new Bike(transmission, engineType, color, brand, day, cc);
               } 

               displayCustomerDetails(name, ic, address, NoPhone);

               System.out.println("Rental detail");
               System.out.println("--------------");
               System.out.println(vehicle.toString());
               
               double total = vehicle.totalPrice();
               gTotal += total ;
              
                System.out.println("Do you want make another rental? (yes/no)");
                String anotherRental = in.nextLine();
                if (anotherRental.equalsIgnoreCase("no")) {
                    System.out.printf("Total rental price for " + name + " is: RM %.2f%n", gTotal);
                    System.out.println("Thank you for using GoEasy Rentals. Goodbye!");
                    
                    break; // Exit the loop and program
                }
                
            } 
            
            data = br.readLine(); //read next line of customer detail
            
        } 
        
        
        br.close();

         
        
     }
     catch (Exception e) {
           System.out.println("An error occurred: " + e.getMessage());
       }
       
    }


    public static void displayCustomerDetails(String name, String ic, String address, String NoPhone) {
        System.out.println("Customer Details:");
        System.out.println("-------------------");
        System.out.println("Name: " + name);
        System.out.println("IC: " + ic);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + NoPhone);

        
    }
}
