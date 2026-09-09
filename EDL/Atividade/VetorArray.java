// IMPLEMENTAÇÃO DE VETOR COM ARRAY

import java.util.Scanner;

class EArrayVazio extends RuntimeException{
    public EArrayVazio(String mensagem){
        super(mensagem);
    }
}
class EArrayCheio extends RuntimeException{
    public EArrayCheio(String mensagem){
        super(mensagem);
    }
}

interface Vetor{
    int size();
    boolean isEmpty();
    Object elemAtRank(int r); // GET - retorna o elemento na posição r
    Object replaceAtRank(int r, Object o); // SET - substitui o elemento na posição r por o e retorna o elemento substituido
    void insertAtRank(int r, Object o); // ADD - insere um novo elemento o na posição r
    Object removeAtRank(int r); // REMOVE - remove e retorna o elemento da posição r
}

public class VetorArray implements Vetor{
    private Object[] array;
    private int size;
    private int capacidade;

    public VetorArray(int capacidade){
        this.size = 0;
        this.capacidade = capacidade;
        this.array = new Object[capacidade];
    }

    @Override
    public int size(){ return size;}

    @Override
    public boolean isEmpty(){ return size() == 0; }

    @Override
    public Object elemAtRank(int r){
        if (isEmpty()){
            throw new EArrayVazio("Array Vazio!");
        }
         return array[r];
    }

    @Override
    public Object removeAtRank(int r){
        if (isEmpty()){
            throw new EArrayVazio("Array Vazio!");
        }
        Object elemento = array[r];
        array[r] = null;
        int ind = r + 1;
        int r_posi = r;
        for (int i = ind; i <= size - 1; i++){
            Object desloc = array[i];
            array[r_posi] = desloc;
            r_posi++;
        }
        size--;
        return elemento;
    }

    @Override
    public void insertAtRank (int r, Object o){
        if (size == capacidade){
            throw new EArrayCheio("Array Cheio!");
        }
        if (r < size){
            array[r] = o;
        }
        else {  // manda todos os elementos a partir de r para a próxima posição
            int inds = size - 1; // decrementa 1 de size para chegar no indice correto
            int prox = size;
            for (int i = inds; i >= r; i--){    // busca do ultimo para o primeiro, andando para a próxima casa
                Object desloc = array[i];
                array[prox] = desloc;
                prox--;
            }
            array[r] = o;   // incrementa no array e na posição desejada
        }
        size++;
    }

    @Override
    public Object replaceAtRank (int r, Object o){
        Object elemento = array[r];
        array[r] = null;
        array[r] = o;

        return elemento;
    }
}