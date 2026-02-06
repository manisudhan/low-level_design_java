import java.util.ArrayList;
import java.util.PriorityQueue;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        PriorityQueue<Integer> upreq = new PriorityQueue<>();
        PriorityQueue<Integer> downpreq = new PriorityQueue<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("press one to start: ");
        int running = sc.nextInt();
        sc.nextLine();
        lift l1 = new lift(0,1);
        if(running == 1){
            while(true){
                System.out.println("lift currently at:"+l1.getFloor());
                System.out.println("enter your floor:");
                int ufloor = sc.nextInt();
                sc.nextLine();
                if(l1.getdirection()==1 && l1.getFloor()<=ufloor){
                    upreq.add(ufloor);
                    //l1.running(upreq,downreq)
                }else if(l1.getdirection()==2 && l1.getFloor()>=ufloor){
                    downpreq.add(ufloor);
                }else if(l1.getdirection()==0){
                    if(ufloor>l1.getFloor()){
                        upreq.add(ufloor);
                    }else{
                        downpreq.add(ufloor);
                    }
                }
                l1.running(upreq, downpreq, l1);
            }
        }
    }
}
