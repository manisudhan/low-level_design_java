
import java.util.*;
public class main {
    public static void main(String[] args){
        Queue<seats> book = new LinkedList<>();
        Queue<waiting> waitinglist = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        Stack<Integer> seats = new Stack<>();
        for(int i=0;i<60;i++){
            seats.push(i);
        }
        
        int waiting = 10;

        while(true){
            System.out.println("1. Book a ticket");
            System.out.println("2. Cancel a ticket");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter your name");
                    String name = sc.next();
                    System.out.println("Enter your age");
                    int age = sc.nextInt();
                    System.out.println("Enter your gender");
                    String gender = sc.next();
                    if(!seats.isEmpty()){
                        int seat = seats.pop();
                        seats s = new seats(name,age,gender,seat);
                        book.add(s);
                        
                        System.out.println("Ticket booked successfully");
                        System.out.println("Your seat number is "+s.getseatno());
                    }
                    else{
                        System.out.println("No seats available");
                        if(waiting>0){
                            System.out.println("Ticket added to waiting list");
                            waiting s = new waiting(name,gender,age);
                            waitinglist.add(s);
                            waiting--;
                            System.out.println("Ticket added to waiting list");
                        }else{
                            System.out.println("No seats available and no waiting list");
                        }
                    }
                    break;

                case 2:
                    System.out.println("Enter your seat number");
                    int no = sc.nextInt();
                    Iterator<seats> it = book.iterator();
                    while(it.hasNext()){
                        seats s = it.next();
                        if(s.getseatno() == no){
                            it.remove();
                            
                            System.out.println("Ticket cancelled successfully");
                            if(waitinglist.size()>0){

                                waiting s1 = waitinglist.poll();
                                seats s2 = new seats(s1.getName(),s1.getAge(),s1.getGender(),no);
                                book.add(s2);
                                
                                System.out.println("Ticket booked successfully for:"+s2.getName());
                                System.out.println("Your seat number is "+s2.getseatno());
                                break;
                            }else{
                                seats.push(no);
                                break;
                            }
                        }
                        
                    }
                    System.out.println("Ticket not found");
                    break;
                case 3:
                    System.exit(0);
                    break;

                }
        }

    }
    
}
