class EPilhaVaziaRN extends RuntimeException {
    public EPilhaVaziaRN(String mensagem){
        super(mensagem);
    }
}

interface StackRN {
    void pushVermelha(Object o);
    void pushPreta(Object o);
    Object popVermelha();
    Object popPreta();
    Object peekVermelha() throws EPilhaVaziaRN;
    Object peekPreta() throws EPilhaVaziaRN;
    boolean isEmpty();
    int sizeVermelho();
    int sizePreto();
}

public class RubroNegra implements StackRN {
    private Object[] array;
    private int topoVermelho;
    private int topoPreto;
    private int capacidade;
    private int sizeTotal;

    public RubroNegra(int capacidade) {
        this.capacidade = capacidade;
        this.array = new Object[capacidade];
        this.topoVermelho = 0;  // início do array
        this.topoPreto = capacidade - 1;    // fim do array
        this.sizeTotal = 0;
    }
    // aumenta o array
    private void redimencionar(int novaCapacidade) {
        Object[] novoArray = new Object[novaCapacidade];    // novo array do tamanho da nova capacidade

        // anda por toda a pilha vermelha e copia os elementos no array novo
        for (int i = 0; i < topoVermelho; i++) {
            novoArray[i] = this.array[i];
        }

        int qntPreto = sizePreto(); // qntPreto = tamanho da pilha preta
        int iPretoAnt = topoPreto + 1;  //topoPreto aponta para o próximo espaço, por isso é preciso voltar um indice para recupera o indice real
        int iPretoNov = novaCapacidade - qntPreto;  //iPetroNov é o nome indice em que a pilha Preta começará a ser escrita

        // anda por toda a pilha preta e copia os elementos no array novo
        for (int i = 0; i < qntPreto; i++) {
            novoArray[iPretoNov + i] = this.array[iPretoAnt + i];
        }
        // atualiza os atributos que usamos durante a classe
        this.array = novoArray;
        this.topoPreto = novaCapacidade - 1 - qntPreto;
        this.capacidade = novaCapacidade;
    }

    @Override
    public int sizeVermelho() {
        return topoVermelho;
    }
    @Override
    public int sizePreto() {
        return capacidade - 1 - topoPreto;
    }

    @Override
    public boolean isEmpty() {
        return sizeTotal == 0;
    }

    @Override // insere um elemento na pilha - VERMELHA
    public void pushVermelha(Object o){
        if (sizeTotal == capacidade) {
            redimencionar(capacidade * 2); // Dobra o tamanho
        }
        array[topoVermelho] = o;    //adiciona
        topoVermelho++; // soma +1
        sizeTotal++;    // soma +1
    }
    @Override // insere um elemento na pilha - PRETA
    public void pushPreta(Object o) {
        if (sizeTotal == capacidade) {
            redimencionar(capacidade * 2); // Dobra o tamanho
        }
        array[topoPreto] = o;
        topoPreto--;    // anda para o próximo espaço da memória
        sizeTotal++;    // soma +1
    }

    @Override
    public Object popVermelha() throws EPilhaVaziaRN { // só preciso do ultimo elemento
        if (topoVermelho == 0) {
            throw new EPilhaVaziaRN("Pilha Vazia!");
        }
        topoVermelho--; // ind começa em 0 e a cada peek => ind++
        Object remove = array[topoVermelho];
        array[topoVermelho] = null;  //limpar o endereço de memória
        sizeTotal--;

        if (capacidade > 10 && sizeTotal <= capacidade / 3) {
            redimencionar(capacidade / 2); // Reduz pela metade
        }

        return remove;
    }
    @Override
    public Object popPreta() throws EPilhaVaziaRN { // só preciso do ultimo elemento
        if (topoPreto == capacidade - 1) {
            throw new EPilhaVaziaRN("Pilha Vazia!");
        }
        topoPreto++; // ind começa em 0 e a cada peek => ind++
        Object remove = array[topoPreto];
        array[topoPreto] = null;  //limpar o endereço de memória
        sizeTotal--;

        if (capacidade > 10 && sizeTotal <= capacidade / 3) {
            redimencionar(capacidade / 2); // Reduz pela metade
        }

        return remove;
    }

    @Override
    public Object peekVermelha() throws EPilhaVaziaRN {
        if (topoVermelho == 0) {
            throw new EPilhaVaziaRN("Pilha Vazia!");
        }
        return array[topoVermelho -1];
    }
    @Override
    public Object peekPreta() throws EPilhaVaziaRN {
        if (topoPreto == capacidade - 1) {
            throw new EPilhaVaziaRN("Pilha Vazia!");
        }
        return array[topoPreto +1];
    }
}