import java.util.ArrayList;
import java.util.List;

public class Reservation {
    private int reservationId;
    private int nights;
    private List<Room> rooms = new ArrayList<>();
    private Payment payment;
    private Guest guest;

    public double getTotalCost() {
        double total = 0.0;
        for (Room room : rooms) {
            total += room.calculateCost(nights);
        }
        return total;
    }

}
