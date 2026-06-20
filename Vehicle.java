    
public abstract class Vehicle {
    
    private String brand;
    private String color;
    private int day;
    private int cc ;

    public Vehicle(String b, String c, int d, int cc) {
        this.brand = b;
        this.color = c;
        this.day = d;
        this.cc = cc;
    }
    // Getters and Setters

    public int getCc() {
        return this.cc;
    }
    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getDay() {
        return day;
    }
    public void setDay(int d) {
        this.day = d;
    }

    public String getColor() {
        return color;
    }
    public void setColor(String c) {
        this.color = c;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String b) {
        this.brand = b;
    }
   

    public abstract double calcPrice();

    public abstract String toString();
    
    public abstract double totalPrice();

}



