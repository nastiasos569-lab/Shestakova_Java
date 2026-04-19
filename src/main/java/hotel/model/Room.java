package hotel.model;

public abstract class Room {
    protected double pricePerNight;
    protected String comfortLevel;

    public Room(double pricePerNight, String comfortLevel) {
        this.pricePerNight = pricePerNight;
        this.comfortLevel = comfortLevel;
    }

    public abstract double calculatePrice(int days);

    public void showInfo() {
        System.out.println("Тип: " + comfortLevel);
        System.out.println("Ціна за ніч: " + pricePerNight);
    }
}
