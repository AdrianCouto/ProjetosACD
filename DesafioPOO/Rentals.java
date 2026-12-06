import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Rentals implements Rentables {

    public List<Rental> rentalsList;

    public Rentals(){
        this.rentalsList = new ArrayList<>();
    }

    @Override 
    public String newRental(int id, int time, boolean haslesson) throws InvalidEquipmentException{
        this.id = id;
        this.time = time;
        this.haslesson = haslesson;
        return "Rental ID: " + id + "\nTime: " + time + "\nTem aulas: " + haslesson;
    }

    @Override 
    public void saveToFile(String filename){
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
        writer.write(listAll());
    } catch (IOException e) {
        System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
    
    @Override 
    public String listAll(){
        for(Rentals rental : rentalsList){
            System.out.println(rental);
        }
        if(rentalsList.isEmpty()){
            return "Lista vazia.";
        }else{
            return "Toda lista impressa.";
        }
    }

    @Override
    public int size(){
        return rentalsList.size();
    }

}
