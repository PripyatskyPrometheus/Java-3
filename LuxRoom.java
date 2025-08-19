public class LuxRoom extends ProRoom {
    public LuxRoom(int numberRoom) {
        super(numberRoom, (int)(Math.random() * 2) + 1, 5000);
    }

    public LuxRoom(int numberRoom, int costNight) {
        super(numberRoom, (int)(Math.random() * 2) + 1, costNight);
    }
}