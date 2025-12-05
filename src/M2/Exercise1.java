package M2;

public class Exercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


        Car carNoArgs = new Car();
        carNoArgs.setVehicle("Crossover");
        carNoArgs.setModel("Corolla Cross");

        Car carParam = new Car("Sedan", "Camry");

        System.out.println("carNoArgs.getModel(): " + carNoArgs.getModel()); // RAV4
        System.out.println("carParam.getModel(): " + carParam.getModel());   // Civic

        System.out.println("carNoArgs -> " + carNoArgs.info());
        System.out.println("carParam  -> " + carParam.info());
	}

}
