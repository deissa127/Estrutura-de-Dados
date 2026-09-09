// IMPLEMENTAÇÃO DE VETOR COM LISTA DUPLAMENTE LIGADA

import java.util.Scanner;

class ListaVaziaException extends Exception {
    public ListaVaziaException(String mensagem){
        super(mensagem);
    }
}

interface VetorLDE{
    int size();
    boolean isEmpty();
    Object elemAtRank(int r) throws ListaVaziaException; // GET - retorna o elemento na posição r
    Object replaceAtRank(int r, Object o) throws ListaVaziaException; // SET - substitui o elemento na posição r por o e retorna o elemento substituido
    void insertAtRank(int r, Object o); // insere um novo elemento o na posição r
    Object removeAtRank(int r) throws ListaVaziaException; // remove e retorna o elemento da posição r
}

public class VetorListaDE implements VetorLDE {

    public class No {
        private Object elemento;
        private No next;
        private No prev;

        public No (Object elemento){
            this.elemento = elemento;
            this.next = null;
            this.prev = null;
        }
        public Object getElemento(){ return elemento; }
        public void setElemento(Object elemento){ this.elemento = elemento; }
        public No getNext(){ return next; }
        public No getPrev(){ return prev; }
        public void setNext(No next){ this.next = next; }
        public void setPrev(No prev){ this.prev = prev; }
    }

    public No head;
    public No tail;
    public int size;

    public VetorListaDE(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Metodo privado auxiliar para evitar repetição do laço for
    private No getNo(int r) {
        No aux = head;
        for (int i = 0; i < r; i++) {
            aux = aux.getNext();
        }
        return aux;
    }

    @Override
    public int size(){ return size; }

    @Override
    public boolean isEmpty(){ return size() == 0; }

    @Override
    public Object elemAtRank(int r) throws ListaVaziaException{
        if (isEmpty()){
            throw new ListaVaziaException("Lista Vetor Vazia!");
        }
        return getNo(r).getElemento();
    }

    @Override
    public Object removeAtRank(int r) throws ListaVaziaException{
        if (isEmpty()){
            throw new ListaVaziaException("Lista Vetor Vazia!");
        }
        No aux = getNo(r);
        Object elemento = aux.getElemento();

        if (size() == 1){   // se só tiver 1 elemnto
            head = null;
            tail = null;
        }
        else if (r == 0){    // remove o 1º elemento
            head = head.getNext();
            head.setPrev(null);
        }
        else if (r == size() - 1){  // remove o ultimo elemento
            tail = tail.getPrev();
            tail.setNext(null);
        }
        else{
            No anterior = aux.getPrev();
            No proximo = aux.getNext();

            anterior.setNext(proximo);
            proximo.setPrev(anterior);
        }
        aux.setNext(null);
        aux.setPrev(null);
        size--;

        return elemento;
    }

    @Override
    public Object replaceAtRank(int r, Object o) throws ListaVaziaException{
        if (isEmpty()){
            throw new ListaVaziaException("Lista Vetor Vazia!");
        }
        No aux = getNo(r);
        Object elemento = aux.getElemento();
        aux.setElemento(o);

        return elemento;
    }

    @Override
    public void insertAtRank(int r, Object o) { // Retorno alterado para void

        No novo = new No(o);

        if (isEmpty()){ // Lista Vazia
            head = novo;
            tail = novo;
        }
        else if (r == 0){ // Inserir no Início
            novo.setNext(head);
            head.setPrev(novo);
            head = novo;
        }
        else if (r == size()){ // Inserir no Fim
            tail.setNext(novo);
            novo.setPrev(tail);
            tail = novo;
        }
        else {
            No proximo = getNo(r);
            No anterior = proximo.getPrev();

            novo.setNext(proximo);
            novo.setPrev(anterior);
            anterior.setNext(novo);
            proximo.setPrev(novo);
        }
        size++;
    }
}