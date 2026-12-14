public class DeluxeRoom extends Room {

    @Override
    public double calculateCost(int nights) {
        return pricePerNight * nights + 15 * nights;
    }

    @Override
    public double calculateRefund(int nights) {
        return calculateCost(nights) * 0.8;
    }
}
