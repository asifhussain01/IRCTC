public class Ticket {
    private int ticketId;
    private User user;
    private Train train;
    private int seatBooked;

    private static int counter=1001;

    public Ticket(User user, Train train, int seatBooked) {
        this.ticketId = ticketId;
        this.user = user;
        this.train = train;
        this.seatBooked = seatBooked;
    }

    public int getTicketId() {
        return ticketId;
    }

    public User getUser() {
        return user;
    }

    public Train getTrain() {
        return train;
    }

    public int getSeatBooked() {
        return seatBooked;
    }

    public static int getCounter() {
        return counter;
    }


    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public void setSeatBooked(int seatBooked) {
        this.seatBooked = seatBooked;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }


    @Override
    public String toString() {
        return "Ticket ID: "+ ticketId +
                " | " + train.getTrainName() +" | Route : "+train.getSource()+ " -> "+ train.getDestination()+
                "| Seats: "+seatBooked+" | Booked By: "+user.getFullName();
    }
}
