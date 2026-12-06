public class Equipment {
    int type;
    String description;
    EquipmentAndValues equipmentAndValues;

    public Equipment(int id) throws InvalidEquipmentException {
        EquipmentAndValues[] values = EquipmentAndValues.values();
        if (id < 1 || id > values.length) {
            throw new InvalidEquipmentException(id, this.getClass().getSimpleName());
        }
        this.type = id;
        this.equipmentAndValues = values[id - 1];
        this.description = this.equipmentAndValues.getDescription();
    }

    public double getValue(int time) {
        int hours = time / Constants.MINUTESPERHOUR;
        int extraMinutes = time % Constants.MINUTESPERHOUR;
        int totalHours = hours + extraMinutes;
        if (extraMinutes > 0) {
            totalHours += 1;
        }
        return equipmentAndValues.getBasicTax() + (totalHours * equipmentAndValues.getTaxPerHour());
    }

    public String getDescription() {
        return description;
    }

    public int getType() {
        return type;
    }

    public String toString() {
        return "Equipment Type: " + type + "\nDescription: " + description;
    }
}
