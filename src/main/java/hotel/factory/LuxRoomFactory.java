package hotel.factory;

import hotel.model.Room;
import hotel.model.LuxRoom;

public class LuxRoomFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new LuxRoom();
    }
}