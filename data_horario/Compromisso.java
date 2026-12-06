public class Compromisso{

    private String descricao;
    private Data data;
    private Horario hora;

    public Compromisso(String desc, Data data, Horario hora){
        this.descricao = desc;
        this.data = data;
        this.hora = hora;
    }

    public void ajustarCompromisso(String desc, Data data, Horario hora){
        this.descricao = desc;
        this.data = data;
        this.hora = hora;
    }

    public String imprimirCompromisso(){
        return descricao + "|" + data + "|" + hora;
    }

}
