import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Rentals implements Rentables, Serializable {
    private List<Rental> rentals;

    public Rentals() {
        this.rentals = new ArrayList<>();
    }

    @Override
    public String newRental(int id, int time, boolean hasLesson) throws InvalidEquipmentException {
        Equipment equip = hasLesson
                ? new EquipmentWithLesson(id)
                : new EquipmentWithoutLesson(id);

        Rental rental = new Rental(time, equip);
        rentals.add(rental);
        return rental.toString();
    }

    @Override
    public void saveToFile(String name) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(name))) {
            oos.writeObject(this);
        }
    }

    @Override
    public String listAll() {
        if (rentals.isEmpty()) {
            return "Nenhuma locação registada.";
        }
        StringBuilder sb = new StringBuilder();
        for (Rental r : rentals) {
            sb.append(r.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }

    @Override
    public int size() {
        return rentals.size();
    }
}