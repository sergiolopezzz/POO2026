public final class Vehicle {

    public enum PlateResult {
        ACCEPTED,
        ACCEPTED_WITH_NORMALIZATION,
        REJECTED
    }

    private String licensePlate;
    private final String brand;
    private int currentSpeed;
    private final int maximumSpeed;
    private static final int SPEED_STEP = 10;

    public Vehicle(String licensePlate, String brand, int maximumSpeed) {
        this.brand = brand;
        this.maximumSpeed = maximumSpeed;
        this.currentSpeed = 0;
        setLicensePlate(licensePlate);
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public int getMaximumSpeed() {
        return maximumSpeed;
    }

    public PlateResult setLicensePlate(String newPlate) {
        if (newPlate == null) {
            return PlateResult.REJECTED;
        }

        String normalized = newPlate.toUpperCase();

        if (!normalized.matches("[A-Z]{3}[0-9]{3}")) {
            return PlateResult.REJECTED;
        }

        boolean wasNormalized = !newPlate.equals(normalized);
        this.licensePlate = normalized;

        return wasNormalized ? PlateResult.ACCEPTED_WITH_NORMALIZATION : PlateResult.ACCEPTED;
    }

    public boolean increaseSpeed() {
        int newSpeed = currentSpeed + SPEED_STEP;
        if (newSpeed <= maximumSpeed) {
            currentSpeed = newSpeed;
            return true;
        }
        return false;
    }

    public boolean decreaseSpeed() {
        int newSpeed = currentSpeed - SPEED_STEP;
        if (newSpeed >= 0) {
            currentSpeed = newSpeed;
            return true;
        }
        return false;
    }
}
