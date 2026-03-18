
import java.util.*;

public class Problem8_ParkingLotManager {

    private Map<String, String> parking = new HashMap<>();

    public void park(String slot, String car) {
        parking.put(slot, car);
    }

    public void leave(String slot) {
        parking.remove(slot);
    }

    public String findCar(String slot) {
        return parking.get(slot);
    }
}
