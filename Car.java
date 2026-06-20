public class Car extends Vehicle{

    private String driveTrain ;
    private int seat ;

    public Car(String dt, int seat ,String b, String c, int d, int cc) {
        super(b, c, d, cc);
        this.driveTrain = dt;
        this.seat = seat;
    }
    // Getters and Setters
    public String getDriveTrain() {
        return driveTrain;
    }
    public void setDriveTrain (String dt) {
        this.driveTrain = dt;
    }
    public int getSeat() {
        return seat;
    }
    public void setSeat(int seat) {
        this.seat = seat;
    }

    //process
    @Override
    public double calcPrice() {
        double totalRate = 0.00;
        double ccRate = 0.00;
        double driveTrainRate = 0.00;
        double seatRate = 0.00;
        double brandRate = 0.00;
        if (super.getCc() == 2000) {
            ccRate = 180.00;
        }
        else if (super.getCc() == 1000) {
            ccRate =  150.00;
        }

        if(driveTrain.equalsIgnoreCase("AWD")) {
            driveTrainRate = 20;
        }
        else if (driveTrain.equalsIgnoreCase("RWD")) {
            driveTrainRate = 10;
        }
        else if (driveTrain.equalsIgnoreCase("FWD")) {
            driveTrainRate = 10;
        }

        if (seat == 4) {
            seatRate = 10;
        }
        else if (seat == 2) {
            seatRate = 5;
        }

        if (super.getBrand().equalsIgnoreCase("toyota")) {
            brandRate = 70;
        }
        else if (super.getBrand().equalsIgnoreCase("proton")) {
            brandRate = 50;
        }

        totalRate = (ccRate + driveTrainRate + seatRate + brandRate);

        return totalRate * super.getDay();
    }
    
      public double totalPrice() {
        double totalPrice = calcPrice() * super.getDay();
        return totalPrice;
    }

    @Override
    public String toString() {
      
        return "\nCar Brand             : " +super.getBrand()+
               "\nEngine's CC           : " +super.getCc()+
               "\nDrivetrain            : " +driveTrain+
               "\nSeats                 : " +seat+
               "\nBase Rate             : RM" +calcPrice()+
               "\nAmount of Days Renting: "+super.getDay()+
               "\nTotal Price           : RM" +totalPrice();

    }

    
}