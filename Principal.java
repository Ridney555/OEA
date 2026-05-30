package OEA2;

public class Principal{
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno(1, "Kimish", 9886630, 11.0);
        Aluno aluno2 = new Aluno(2, "Haaland", 9825671, 15.5);
        Aluno aluno3 = new Aluno(3, "Wesley", 9939771, 5.5);
        Aluno aluno4 = new Aluno(4, "Ronaldo", 9777877, 17.7);

    
        Fila fila = new Fila();
        fila.inserir(aluno1);
        fila.inserir(aluno2);
        fila.inserir(aluno3);
        fila.inserir(aluno4);

        

        Pilha pilha = new Pilha();
        pilha.push();
        pilha.push();
        pilha.push();
        pilha.push();
    }
}
