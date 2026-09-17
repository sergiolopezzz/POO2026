public class TestVehicle {

    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("abc123", "Mazda", 120);

        System.out.println("Placa: " + vehicle.getLicensePlate()
                + " | Marca: " + vehicle.getBrand()
                + " | Velocidad: " + vehicle.getCurrentSpeed());

        Vehicle.PlateResult plateResult1 = vehicle.setLicensePlate("xyz789");
        System.out.println("Registrar placa 'xyz789' -> " + plateResult1 + " -> " + vehicle.getLicensePlate());

        Vehicle.PlateResult plateResult2 = vehicle.setLicensePlate("ABC12");
        System.out.println("Registrar placa 'ABC12' -> " + plateResult2);

        for (int i = 0; i < 15; i++) {
            boolean accelerated = vehicle.increaseSpeed();
            if (!accelerated) {
                System.out.println("No se pudo superar la velocidad maxima. Velocidad actual: "
                        + vehicle.getCurrentSpeed());
                break;
            }
        }

        System.out.println("Velocidad tras acelerar varias veces: " + vehicle.getCurrentSpeed());

        Vehicle stoppedVehicle = new Vehicle("DEF456", "Renault", 100);
        boolean decelerateWhenStopped = stoppedVehicle.decreaseSpeed();
        System.out.println("Intentar frenar estando detenido -> " + (decelerateWhenStopped ? "Aceptado" : "Rechazado"));
    }
}
