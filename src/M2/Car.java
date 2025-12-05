package M2;

public class Car {

    private String vehicle; 
    private String model;  

    // No-Args Constructor
    public Car() {
        this.vehicle = "";
        this.model = "";
    }

    // Parameterized Constructor
    public Car(String vehicle, String model) {
        this.vehicle = vehicle;
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String info() {
        return "Vehicle: " + vehicle + ", Model: " + model;
    }
	
	
}
