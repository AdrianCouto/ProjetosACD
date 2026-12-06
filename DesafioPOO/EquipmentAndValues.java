import java.io.Serializable;

public enum EquipmentAndValues implements Serializable {
    ONE("jet ski", 50.0, 30.0),
    TWO("barco pontão", 40.0, 30.0),
    THREE("barco a remo", 15.0, 20.0),
    FOUR("canoa", 12.0, 20.0),
    FIVE("caiaque", 10.0, 20.0),
    SIX("cadeira de praia", 2.0, 5.0),
    SEVEN("guarda-sol", 1.0, 5.0),
    EIGHT("gazebo", 3.0, 7.0);

    private String description;
    private double basicTax;
    private double taxPerHour;
    private boolean canHaveLesson;

    private EquipmentAndValues(String desc, double tax, double perHour) {
        this.description = desc;
        this.basicTax = tax;
        this.taxPerHour = perHour;
        this.canHaveLesson = ordinal() <= 4;
    }

    public String getDescription() {
        return description;
    }

    public double getBasicTax() {
        return basicTax;
    }

    public double getTaxPerHour() {
        return taxPerHour;
    }

    public boolean canHaveLesson() {
        return canHaveLesson;
    }
}