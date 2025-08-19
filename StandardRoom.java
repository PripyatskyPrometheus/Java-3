public class StandardRoom extends ProRoom {
    public StandardRoom(int numberRoom) {
        super(numberRoom, (int)(Math.random() * 3) + 1, 2000);
    }
}