public abstract class Room {
    protected int roomNumber;
    protected double pricePerNight;

    public abstract double calculateCost(int nights);

    public abstract double calculateRefund(int nights);

}
