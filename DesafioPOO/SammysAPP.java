import javax.swing.JOptionPane;

public class SammysAPP {
    private final Rentables rentables;

    public SammysAPP(Rentables rentables) {
        this.rentables = rentables;
    }

    public void run() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("Código do equipamento (1 a 8):"));
            int time = Integer.parseInt(JOptionPane.showInputDialog("Tempo em minutos:"));
            int lessonOpt = JOptionPane.showConfirmDialog(null, "Inclui aula?", "Aula", JOptionPane.YES_NO_OPTION);
            boolean hasLesson = (lessonOpt == JOptionPane.YES_OPTION);

            String summary = rentables.newRental(id, time, hasLesson);
            JOptionPane.showMessageDialog(null, summary);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Entrada numérica inválida: " + e.getMessage());
        } catch (InvalidEquipmentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static void main(String[] args) {
        Rentables domain = new Rentals();
        new SammysAPP(domain).run();
    }
}
