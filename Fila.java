package OEA2;

public class Fila {
    //atributos
    private No inicio;
    private No fim;

    //construtor
    public Fila(){
        inicio = null;
        fim = null;
    }
    private boolean vazio(){
        return (inicio == null || fim == null);
    }
    
    public void inserir(){
        No novo = new No(); 

        if(vazio()){ //lista vazia
            this.inicio = novo;
            this.fim = novo;
        }else{ //lista nao esta vazia
            fim.setProx(novo);
            fim = novo;
        }
    }
    public int retirar(){
        int info; 
        if (vazio()) {
            System.out.println(" --> Fila vazia <--");
            return -1; //a fila esta vazia
        }
        info = inicio.getInfo();
        inicio = inicio.getProx();
        return info; //devolve o elemento no inicio da fila
    }
    public void remover(){
        int info; 
        if (vazio()) {
            System.out.println(" --> Fila vazia <--");
            return; //a fila esta vazia
        }
        inicio = inicio.getProx();
    }
}
