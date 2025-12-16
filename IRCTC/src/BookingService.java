import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;

public class BookingService {

    private List<Train> trainsList = new ArrayList<>();
    private List<Ticket> ticketsList = new ArrayList<>();

    public BookingService() {
        trainsList.add(new Train(101,"Rajdhani Express","Delhi","Nagpur",100));
        trainsList.add(new Train(102,"Shatabdi Express","Delhi","Mumbai",60));
        trainsList.add(new Train(103,"Durunto Express","Agra","Delhi",70));
        trainsList.add(new Train(104,"vande Bharat Express","Delhi","Goa",100));
        trainsList.add(new Train(105,"Intercity","Kolkata","Manali",90));
        trainsList.add(new Train(106,"Tejas Express","Delhi","Bengaluru",80));
    }

    /// searchTrain
    public List<Train> getTrainsList(String source, String destination) {
         List<Train> res = new ArrayList<>();

         for(Train train:trainsList) {
             if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination))
             {
                 res.add(train);
             }
         }

         return res;
    }

    /// Book Ticket

    public Ticket bookTicketsList(User user, int trainId, int seatCount) {
            for( Train  train:trainsList) {
                //book based on trainId
                if(train.getTrainID() ==  trainId) {
                    if(train.bookSeat(seatCount)){
                       Ticket ticket = new Ticket(user,train,seatCount);
                       ticketsList.add(ticket);
                       return ticket;
                    }
                    else{
                        System.out.println("No enough seats available");
                        return null;
                    }
                }

            }
        System.out.println("Train ID not found");
        return null;
    }
    

   public List<Ticket> getTicketsList(User user) {
        List<Ticket> res = new  ArrayList<>();

        for(Ticket ticket:ticketsList) {
            if(ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())) {
                res.add(ticket);
            }
        }
        return res;
   }


   public boolean cancelTicket(int ticketId, User user) {
         Iterator<Ticket> iterator = ticketsList.listIterator();;

        while(iterator.hasNext()) {
              Ticket ticket = iterator.next();

              if(ticket.getTicketId() == ticketId &&
                      ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())) {
                  Train train=ticket.getTrain();
                  train.cancelSeat(ticketId);
                  iterator.remove();
                  System.out.println("Ticket "+ticketId+" cancelled Successfully");
                  return true;
              }


        }
       System.out.println("Ticket not found or does not belong to current user");
       return false;
   }



   public void listAllTrains() {
       System.out.println("List of all trains:");
       for(Train train:trainsList) {
           System.out.println(train);
       }
   }

}
