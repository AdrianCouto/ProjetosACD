public class Lembrete{

    String descricao;
    Data data;

    public Lembrete(String desc, Data data){
        this.data = data;
        this.descricao = desc;
    }

    public void ajustarLembrete(String desc, Data data){
        this.descricao = desc;
        this.data = data;
    }

    public String imprimirLembrete(){

        System.out.printf("%d", data);
        return descricao;

    }

}
