package hotel.factory;

import hotel.model.Room;
import hotel.model.StandardRoom;

public class StandardRoomFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new StandardRoom();
    }
}