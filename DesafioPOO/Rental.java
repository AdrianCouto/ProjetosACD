import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Rental {

    long contract;
    int time;
    double price;
    Equipment equipment;

    public Rental(int time, Equipment equipment) {
        this.contract = generateContractNumber();
        this.time = time;
        this.price = totalPrice(equipment);
        this.equipment = equipment;
    }
    
    double totalPrice(Equipment equipment) {
        double pricePerHour = equipment.getValue(time);
        return pricePerHour;
    }

    String toString(Equipment equipment) {
        return "Contract: " + contract + "\nTime: " + time + "\nPrice: " + price + "\nEquipment: " + equipment.getType();
    }

    private long generateContractNumber() {
        return (long) (Math.random() * 1000000);
    }

    public void saveToFile(String name) throws IOException {
        name = "contracts.txt";
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(name))) {
            writer.write(String.valueOf(contract));
        }
    }

}
