package hotel.model;

public class VipRoom extends Room {

    public VipRoom() {
        super(2000, "VIP");
    }

    @Override
    public double calculatePrice(int days) {
        // Наприклад: +50% за преміум сервіс
        return pricePerNight * days * 1.5;
    }
}
