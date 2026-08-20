// Implemente os TADs Pilha utilizando a estrutura de dados concreta lista simplesmente encadeada.

class PilhaVaziaException extends Exception {
    public PilhaVaziaException(String mensagem){
        super(mensagem);
    }
}

interface Pilha {
    void push(Object o);
    Object pop() throws PilhaVaziaException;
    Object peek() throws PilhaVaziaException;
    boolean isEmpty();
}

public class PEncadeada implements Pilha{

    private class No {
        private Object elemento;
        private No proximo;

        public No(Object elemento){
            this.elemento = elemento;
            this.proximo = null;
        }
        public Object getElemento(){ return elemento; }
        public No getProximo(){ return proximo; }
        public void setProximo(No proximo){ this.proximo = proximo; }
    }

    public No topo;
    public int qnt;

    public PEncadeada() {
        this.topo = null;
        this.qnt = 0;
    }

    @Override // retorna se a pilha está vazia ou não
    public boolean isEmpty(){
        return qnt == 0; // true -> vazia, false -> cheia
    }

    @Override // insere um elemento na pilha
    public void push(Object o) {
        No novo = new No(o); // independendo de ter algum elemento na pilha ou não,
        novo.setProximo(topo);  // as mudanças de valores de topo e getProximo são iguais
        topo = novo;
        qnt++;
    }

    @Override // remove e retorna o ultimo elemento
    public Object pop() throws PilhaVaziaException{
        if (isEmpty()){ // se true
            throw new PilhaVaziaException("Pilha Vazia");
        } else {
            Object rmv = topo.getElemento();    // (rmv == ultimo elemento da pilha) guarda informação de topo
            topo = topo.getProximo();   // topo agora é o nó anterior
            qnt--;
            return rmv;
        }
    }

    @Override // retorna o elemento do topo sem remover
    public Object peek() throws PilhaVaziaException{
        if(isEmpty()) {
            throw new PilhaVaziaException("Pilha vazia");
        }
        return topo.getElemento();
    }
}
