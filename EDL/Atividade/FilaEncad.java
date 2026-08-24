// Implemente os TADs Fila utilizando a estrutura de dados concreta lista simplesmente encadeada.

class EFilaVazia extends RuntimeException {
    public EFilaVazia(String mensagem){
        super(mensagem);
    }
}
interface Fila {
    void insert(Object o);
    Object remove() throws EFilaVazia;
    Object first() throws EFilaVazia;
    int size();
    boolean isEmpty();
}
public class FilaEncad implements Fila{

    public class No {
        private Object item;
        private No next;

        public No(Object item){
            this.item = item;
            this.next = null;
        }
        public Object getItem(){return item; }
        public No getNext(){return next; }
        public void setNext(No proximo){this.next = proximo; }
    }

    public No tail;
    public No head;
    public int size;

    public FilaEncad(){
        this.tail = null;
        this.head = null;
        this.size = 0;
    }
    @Override
    public int size(){ return size; }

    @Override
    public boolean isEmpty(){ return size == 0; }

    @Override
    public Object first() throws EFilaVazia {
        if (isEmpty()){
            throw new EFilaVazia("Fila Vazia!");}
        return head.getItem();  //retorna elemento do Nó head
    }

    @Override
    public Object remove() throws EFilaVazia{ //só preciso me preocupar com o primeiro saindo da fila, já que em fila o primeiro que entra, é o primeiro a sair
        if (isEmpty()){
            throw new EFilaVazia("Fila Vazia!");}
        Object pop = head.getItem();    //guarda o elemento do Nó head na variável pop
        head = head.getNext();  //muda o valor de head para o próximo Nó da fila
        size--; //decrementa size
            // Se a fila esvaziou após a remoção, o tail precisa virar null também
        if (isEmpty()) {
            tail = null;
        }
        return pop; //retorna elemento do antigo Nó head
    }

    @Override
    public void insert(Object o) {
        No novo = new No(o);    //Nó novo com o elemento o "Object o"
        if (isEmpty()) {
            head = novo;    //se não tiver ninguem na Fila
        } else {
            tail.setNext(novo); //mudei para onde o ponteiro aponta. No caso, novo é pra onde o Nó tail aponta
        }
        tail = novo;
        size++;
    }
}