package OEA2;

public class Aluno {
    private int id;
    private String nome;
    private int telefone;
    private double nota;

    public Aluno(){
        this.id = '0';
        this.nome = "";
        this.telefone = ' ';
        this.nota = 0.0;
    }

    public Aluno(int id, String nome, int telefone, double nota){
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.nota = nota;
    }

    @Override
    public String toString(){
        return "---> Aluno <---"+
                "id: " +id+ "\n"+
                "nome: " +nome+ "\n"+
                "telefone: " +telefone+ "\n"+
                "nota: " +nota+ "\n";
    }
}
