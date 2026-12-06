import java.io.Serializable;

public class Lesson implements Serializable {
    public static double value = 20.0;
    private Equipment equipment;

    public Lesson(Equipment equipment) {
        this.equipment = equipment;
    }

    public double getValue(int time) {
        return value;
    }

    public Equipment getEquipment() {
        return equipment;
    }
}