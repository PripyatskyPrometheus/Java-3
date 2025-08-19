public class Main {
    public static void main(String[] args) {
        RoomService<Room> service = new RealizationRoomService();
    
        Room standard = new StandardRoom(212);
        Room ultraLux = new UltraLuxRoom(501);
        Room economy = new EconomyRoom(327);
        Room lux = new LuxRoom(21);
        try {
            service.reserve(standard);
            service.reserve(ultraLux);
            service.reserve(economy);
            service.reserve(lux);
            service.reserve(standard);
        } catch (AlreadyRoomBooked err) {
            System.err.println("\n" + err.getMessage() + "\n");
        }

        service.clean(standard);  
        service.clean(ultraLux); 
        service.clean(economy); 
        service.clean(lux);
        System.out.println("\n");
        service.free(standard);  
        service.free(ultraLux); 
        service.free(economy); 
        service.free(lux);        
    }
}