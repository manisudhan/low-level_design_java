import java.util.PriorityQueue;

public class lift {
    private int floor;
    private int direction;

    public lift(int floor,int direction){
        this.floor = floor;
        this.direction = direction;
    }

    public int getFloor() {
        return floor;
    }
    // 1 for up and 2 for down
    public int getdirection(){
        return direction;
    }

    public void setfloor(int p){
        this.floor = p;
    }
    public void setdirection(int p){
        this.direction = p;
    }

    public void running(PriorityQueue<Integer> pp,PriorityQueue<Integer> qq,lift l1){
        while(true){
            if(l1.getdirection()==1 && l1.getFloor()<5) {
                Integer p = pp.poll();
                System.out.println("lift is currently stopping at:"+p+" up");
                l1.setfloor(p);
            }if(l1.getdirection()==2 && l1.getFloor()>=1){
                Integer q = qq.poll();
                System.out.println("lift is currently stopping at:"+q+" down");
                l1.setfloor(q);
            }if(l1.getdirection()==0 && !pp.isEmpty()){
                Integer p = pp.poll();
                System.out.println("lift is currently stopping at:"+p+" up");
                l1.setfloor(p);
                l1.setdirection(1);
            }if(l1.getdirection()==0 && !qq.isEmpty()){
                Integer q = qq.poll();
                System.out.println("lift is currently stopping at:"+q+" down");
                l1.setfloor(q);
                l1.setdirection(2);
            }
            if(l1.getFloor()==5){
                l1.setdirection(2);
            }if(l1.getFloor()==0){
                l1.setdirection(1);
            }

            if(pp.isEmpty() && qq.isEmpty()){
                l1.setdirection(0);
                break;
                
            }
        }
    }


}
