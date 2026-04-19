package hotel.model;

public class Booking {
    private Room room;
    private int days;

    public Booking(Room room, int days) {
        this.room = room;
        this.days = days;
    }

    public void printBookingInfo() {
        room.showInfo();
        System.out.println("Кількість днів: " + days);
        System.out.println("Загальна вартість: " + room.calculatePrice(days));
    }
}