public class Suite extends Room {

    @Override
    public double calculateCost(int nights) {
        return (pricePerNight * nights + 50) * (nights >= 7 ? 0.9 : 1.0);
    }

    @Override
    public double calculateRefund(int nights) {
        return (calculateCost(nights) - 50) * 0.5;
    }
}
