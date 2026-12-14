public class StandardRoom extends Room {

    @Override
    public double calculateCost(int nights) {
        return pricePerNight * nights;
    }

    @Override
    public double calculateRefund(int nights) {
        return calculateCost(nights);
    }
}
