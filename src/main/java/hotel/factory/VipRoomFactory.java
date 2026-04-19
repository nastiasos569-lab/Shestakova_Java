package hotel.factory;

import hotel.model.Room;
import hotel.model.VipRoom;

public class VipRoomFactory extends RoomFactory {

    @Override
    public Room createRoom() {
        return new VipRoom();
    }
}