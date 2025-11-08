public class Vehicle {

    private String vehicleId;
    private String brand;
    private double dailyRate;


    public Vehicle(String vehicleId, String brand, double dailyRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.dailyRate = dailyRate;
    }


    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public double getDailyRate() {
        return dailyRate;
    }


    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }


    @Override
    public String toString() {
        return "ID: " + vehicleId + ", Brand: " + brand + ", Daily Rate: " + String.format("%.2f", dailyRate);
    }
}
