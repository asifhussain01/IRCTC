public class Train {

    private int trainID;
    private String trainName;
    private String source;
    private String destination;
    private int totalSeat;

    private int availableSeat;

    public Train(int trainID, String trainName, String source, String destination, int totalSeat) {
        this.trainID = trainID;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeat = totalSeat;
        this.availableSeat = totalSeat;

    }

    public int getTrainID() {
        return trainID;
    }

    public String getTrainName() {
        return trainName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getTotalSeat() {
        return totalSeat;
    }

    public int getAvailableSeat() {
        return availableSeat;
    }

    public void setTrainID(int trainID) {
        this.trainID = trainID;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTotalSeat(int totalSeat) {
        this.totalSeat = totalSeat;
    }

    public void setAvailableSeat(int availableSeat) {
        this.availableSeat = availableSeat;
    }



    public boolean bookSeat(int count){
       if(count<=availableSeat){
           availableSeat -= count;
           return true;
       }
       return false;

    }


    public void cancelSeat(int count){
       totalSeat += count;

    }

    @Override
    public String toString() {
        return trainName + " ("+ trainID +")" + source + " -> "+ destination + "   seatAvailable : " +  availableSeat;
    }
}
