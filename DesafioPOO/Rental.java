public class Rental {

    long contract;
    int time;
    double price;

    public Rental(int time, Equipment equipment) {
        this.contract = generateContractNumber();
        this.time = time;
        this.price = calculatePrice(equipment);
    }
    
    double calculatePrice(Equipment equipment) {
        double pricePerHour = equipment.getPricePerHour();
        return pricePerHour * time;
    }

    String toString(Equipment equipment) {
        return "Contract: " + contract + "\nTime: " + time + "\nPrice: " + price + "\nEquipment: " + equipment.getName();
    }

}
