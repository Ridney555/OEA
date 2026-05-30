package OEA2;

public class Pilha {    //Pilha LIFO (last in, firts out)
    private No inicio;
    private No fim;   
    
    public Pilha() {
        this.inicio = null;
        this.fim = null;
    }

    public boolean vazio(){
        return (inicio == null || fim == null);
    }

    public void push(){
        No novo = new No();
        if(vazio()){
            inicio = novo; //se incio e igual a novo, entao 
            fim = novo;    //o ultimo sera o novo incio
        }else{
            novo.setProx(inicio);
            inicio.setAnt(novo);
            inicio = novo;
        }
    }

    public void pop(){
        No novo = new No();
        if(vazio()){
            if(inicio == fim){
                inicio = null;
                fim = null;
            }else{
                inicio = inicio.getProx();
                inicio.setAnt(null);
            }
        }
    }

    public void limpar(){
        inicio = null;
        fim = null;
    }
}
