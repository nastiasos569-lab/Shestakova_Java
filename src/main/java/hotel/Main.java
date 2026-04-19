package hotel;
import hotel.factory.*;
import hotel.model.*;

public class Main {
    public static void main(String[] args) {
        // Стандартний номер
        RoomFactory standardFactory = new StandardRoomFactory();
        Room standardRoom = standardFactory.createRoom();
        Booking booking1 = new Booking(standardRoom, 3);
        booking1.printBookingInfo();

        System.out.println("------------");

        // Люкс номер
        RoomFactory luxFactory = new LuxRoomFactory();
        Room luxRoom = luxFactory.createRoom();

        Booking booking2 = new Booking(luxRoom, 2);
        booking2.printBookingInfo();
        
        System.out.println("------------");
        // VIP номер
        RoomFactory vipFactory = new VipRoomFactory();
        Room vipRoom = vipFactory.createRoom();

        Booking booking3 = new Booking(vipRoom, 1);
        booking3.printBookingInfo();
    }
}
