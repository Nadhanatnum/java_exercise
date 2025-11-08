public class Car {
   
    private String licensePlate;
    private String model;
    private double fuelLevel;


    public Car(String licensePlate, String model, double fuelLevel) {
        this.licensePlate = licensePlate;
        this.model = model;
        setFuelLevel(fuelLevel);  
    }


    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setFuelLevel(double fuelLevel) {
        if (fuelLevel >= 0) {
            this.fuelLevel = fuelLevel;
        } else {
            System.out.println("Fuel level must be >= 0.");
        }
    }
}
