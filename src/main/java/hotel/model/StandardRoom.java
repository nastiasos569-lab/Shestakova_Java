package hotel.model;

public class StandardRoom extends Room {

    public StandardRoom() {
        super(500, "Стандарт");
    }

    @Override
    public double calculatePrice(int days) {
        return pricePerNight * days;
    }
}