package lab7;

public class Sensor {
    private int id;
    private String type;
    private int value;

    public Sensor(int id, String type, int value) {
        this.id = id;
        this.type = type;
        this.value = value;
    }
    public int getId() {
        return id;
    }
    public String getType() {
        return type;
    }
    public int getValue() {
        return value;
    }
    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", value=" + value +
                '}';
    }
}
