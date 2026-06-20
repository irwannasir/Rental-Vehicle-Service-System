public class Bike extends Vehicle {

    private String engineType;
    private String transmission;

    public Bike(String transmission, String engineType, String color, String brand, int day, int cc) {
        super(color, brand, day, cc);
        this.engineType = engineType;
        this.transmission = transmission;
    }

    // Getters and Setters
    public String getTransmission() {
        return this.transmission;
    }

    public void setTransmission(String transmission) {
        this.transmission = transmission;
    }

    public String getEngineType() {
        return this.engineType;
    }

    public void setEngineType(String engineType) {
        this.engineType = engineType;
    }

    //Processor
    @Override
    public double calcPrice() {
        double baseRate = 0.0;

        if (engineType.equalsIgnoreCase("Electric")) {
            if (transmission.equalsIgnoreCase("5")) {
                baseRate = 10;
            } else if (transmission.equalsIgnoreCase("6")) {
                baseRate = 12;
            } else {
                System.out.println("Invalid transmission");
            }
        } else if (engineType.equalsIgnoreCase("Petrol")) {
            if (transmission.equalsIgnoreCase("5")) {
                baseRate = 5;
            } else if (transmission.equalsIgnoreCase("6")) {
                baseRate = 8;
            } else {
                System.out.println("Invalid transmission");
            }
        } else {
            System.out.println("Invalid engine type");
        }

        //price based on cc
        int cc = getCc();
        if (cc <= 150) {
            baseRate += 0;
        } else if (cc <= 250) {
            baseRate += 2;
        } else if (cc <= 500) {
            baseRate += 4;
        } else {
            baseRate += 6;
        }

        return baseRate;
    }
    
      public double totalPrice() {
        double totalPrice = calcPrice() * super.getDay();
        return totalPrice;
    }

    // Printer
 
    public String toString() {
        
        return "\nEngine Type   : " + getEngineType() +
               "\nTransmission  : " + getTransmission() +
               "\nBase Rate     : " + calcPrice() +
               "\nTotal Price   : " + totalPrice();
    }
}
