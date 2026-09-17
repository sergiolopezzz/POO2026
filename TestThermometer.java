public class TestThermometer {

    public static void main(String[] args) {
        Thermometer thermometer = new Thermometer(20.0);

        System.out.println("Temperatura inicial: " + thermometer.getTemperature());

        boolean result1 = thermometer.setTemperature(35.5);
        System.out.println("Intento de registrar 35.5 -> " + (result1 ? "Aceptado" : "Rechazado"));
        System.out.println("Temperatura actual: " + thermometer.getTemperature());

        boolean result2 = thermometer.setTemperature(150.0);
        System.out.println("Intento de registrar 150.0 -> " + (result2 ? "Aceptado" : "Rechazado"));
        System.out.println("Temperatura actual: " + thermometer.getTemperature());

        boolean result3 = thermometer.setTemperature(-60.0);
        System.out.println("Intento de registrar -60.0 -> " + (result3 ? "Aceptado" : "Rechazado"));
        System.out.println("Temperatura actual: " + thermometer.getTemperature());

        boolean result4 = thermometer.setTemperature(-50.0);
        System.out.println("Intento de registrar -50.0 -> " + (result4 ? "Aceptado" : "Rechazado"));
        System.out.println("Temperatura actual: " + thermometer.getTemperature());
    }
}
