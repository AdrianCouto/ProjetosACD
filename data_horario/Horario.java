public class Horario {
    private int hora;
    private int min;

    public Horario(int hora, int min) {
        validarHorario(hora, min);
        this.hora = hora;
        this.min = min;
    }

    public void ajustarHorario(int hora, int min) {
        validarHorario(hora, min);
        this.hora = hora;
        this.min = min;
    }

    private void validarHorario(int hora, int min) {
        if (!horarioEValido(hora, min)) {
            throw new IllegalArgumentException("Horário inválido! Hora deve estar entre 0-23 e minuto entre 0-59.");
        }
    }

    private boolean horarioEValido(int hora, int min) {
        return !(hora > 23 || hora < 0 || min < 0 || min > 59);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hora, min);
    }
}