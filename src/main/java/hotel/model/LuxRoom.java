package hotel.model;

public class LuxRoom extends Room {

    public LuxRoom() {
        super(1200, "Люкс");
    }

    @Override
    public double calculatePrice(int days) {
        return pricePerNight * days * 1.2; // +20% сервіс
    }
}