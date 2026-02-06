
public class Vehicle {
    private vehicletype type;
    private int id;
    public Vehicle(vehicletype type,int id){
        this.type = type;
        this.id = id;
    }
    public vehicletype getType(){
        return type;
    }
    public int getId(){
        return id;
    }

    
}
