import java.util.ArrayList;
import java.util.List;

public class Guest {
    private String name;
    private String email;
    private String phoneNum;

    List<Reservation> reservations = new ArrayList<>();

    Guest(String name, String email, String PhoneNum) {
        this.name = name;
        this.email = email;
        this.phoneNum = PhoneNum;
    }
}
