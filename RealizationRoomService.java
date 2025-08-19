public class RealizationRoomService implements RoomService<Room> {
    @Override
    public void clean(Room room) {
        System.out.println("Номер " + room.getNumberRoom() + " успешно убран");
    }

    @Override
    public void reserve(Room room) throws AlreadyRoomBooked {
        if (room.getIsBooked()) 
            throw new AlreadyRoomBooked("Ошибка: номер " + room.getNumberRoom() + " уже забронирован");
        room.setBooked(true);
        System.out.println("Номер " + room.getNumberRoom() + " стоимостью " + room.getCostNight() + 
        " рублей на "+ room.getMaxPeople() +" постояльцев успешно забронирован");
    }

    @Override
    public void free(Room room) {
        room.setBooked(false);
        System.out.println("Номер " + room.getNumberRoom() + " освобождён");
    }
}