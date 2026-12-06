public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        dataEValida(dia, mes, ano);
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public void ajustarData(int dia, int mes, int ano) {
        dataEValida(dia, mes, ano);
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }

    private void dataEValida(int dia, int mes, int ano) {
        if (mes > 12 || mes < 1) {
            throw new IllegalArgumentException("Mês inválido, deve estar entre 1 - 12");
        }

        boolean bissexto = (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);

        if (mes == 2) {
            if (!bissexto && (dia > 28 || dia < 1)) {
                throw new IllegalArgumentException("Dia inválido, deve estar entre 1 - 28");
            }
            if (bissexto && (dia > 29 || dia < 1)) {
                throw new IllegalArgumentException("Dia inválido, deve estar entre 1 - 29 (ano bissexto)");
            }
        } else if ((mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12)
                && (dia > 31 || dia < 1)) {
            throw new IllegalArgumentException("Dia inválido, deve estar entre 1 - 31");
        } else if ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && (dia > 30 || dia < 1)) {
            throw new IllegalArgumentException("Dia inválido, deve estar entre 1 - 30");
        }
    }
}