public abstract class Room {
    private int numberRoom;
    private int maxPeople;
    private int costNight;
    private boolean isBooked;

    public Room (int numberRoom, int maxPeople, int costNight) {
    this.numberRoom = numberRoom;
    this.maxPeople = maxPeople;
    this.costNight = costNight;
    this.isBooked = false;
    }

    public int getCostNight() {
        return costNight;
    }

    public int getMaxPeople() {
        return maxPeople;
    }

    public int getNumberRoom() {
        return numberRoom;
    }

    public boolean getIsBooked(){
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}