import java.time.LocalTime;
import java.util.*;

public class Parking {

    private int smallSlot, mediumSlot, largeSlot;

    private List<Parked> smallSlots = new ArrayList<>();
    private List<Parked> mediumSlots = new ArrayList<>();
    private List<Parked> largeSlots = new ArrayList<>();

    public Parking(int small, int medium, int large) {
        this.smallSlot = small;
        this.mediumSlot = medium;
        this.largeSlot = large;
    }

    public void park(Vehicle v) {
        if (v.getType() == vehicletype.bike && smallSlot > 0) {
            smallSlot--;
            smallSlots.add(new Parked(v.getId(), LocalTime.now(), true));
            System.out.println("Bike parked");
        }
        else if (v.getType() == vehicletype.car && mediumSlot > 0) {
            mediumSlot--;
            mediumSlots.add(new Parked(v.getId(), LocalTime.now(), true));
            System.out.println("Car parked");
        }
        else if (v.getType() == vehicletype.truck && largeSlot > 0) {
            largeSlot--;
            largeSlots.add(new Parked(v.getId(), LocalTime.now(), true));
            System.out.println("Truck parked");
        }
        else {
            System.out.println("No slot available");
        }
    }

    public void unpark(Vehicle v) {
        List<Parked> list = null;

        if (v.getType() == vehicletype.bike) list = smallSlots;
        else if (v.getType() == vehicletype.car) list = mediumSlots;
        else if (v.getType() == vehicletype.truck) list = largeSlots;

        Iterator<Parked> it = list.iterator();
        while (it.hasNext()) {
            Parked p = it.next();
            if (p.getId() == v.getId()) {
                it.remove();
                if (v.getType() == vehicletype.bike) smallSlot++;
                if (v.getType() == vehicletype.car) mediumSlot++;
                if (v.getType() == vehicletype.truck) largeSlot++;
                System.out.println("Vehicle unparked");
                return;
            }
        }

        System.out.println("Vehicle not found");
    }
}
