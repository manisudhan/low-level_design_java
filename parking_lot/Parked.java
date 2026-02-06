import java.time.LocalTime;

public class Parked {
    private int id;
    private LocalTime time;
    private boolean occupied;

    public Parked(int id, LocalTime time, boolean occupied){
        this.time = time;
        this.occupied = occupied;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public LocalTime getTime() {
        return time;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    
}
