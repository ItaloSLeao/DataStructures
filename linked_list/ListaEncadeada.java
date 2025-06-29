public class ListaEncadeada <T>{
    private Element head;
    private Element tail;

    public final class Element{//isso aqui é declarando uma classe dentro de outra classe
        T data;
        Element next;

        Element(T data, Element next){
            this.data = data;
            this.next = next;
        }

        public  T getData(){
            return data;
        }

        public Element getNext(){
            return next;
        }
    }

    public  ListaEncadeada(){
        head = null;
        tail = null;
    }

    public boolean estaVazia(){
        return head == null;
        /*Não precisamos verificar o tail, pois se o head está como null e o head representa o início da lista, 
         * então já podemos dizer que se o head está vazio não há nenhum elemento na lista e o tail tbm é null.
         */
    }

    public void inserirInicio(T item){
        Element temp = new Element (item,head);

        if(head == null){
            tail= temp;
        }
        head = temp;
    }

    public void inserirFim(T item){
        Element temp = new Element(item, null);

        if(head==null){
            head = temp;
        }else{
            tail.next = temp;
        }
        tail = temp;
        /*Se aqui não tivesse o tail a gente teria que percorrer a lista desde o head o que demandaria um maior custo, 
         * mas como temos o tail já sabemos que é o último elemento, assim não precisa percorrer toda a lista
         */
    }

    public void imprimir(){
        Element ptr = head;
        System.out.println("[");
        while (ptr !=null){
            System.out.println(ptr.data + "␣−>␣");
            ptr = ptr.next;
        }
        System.out.println("null]");
    }

    public void extrair (T item){
        Element ptr = head;
        Element prevPtr = null;

        while(ptr!= null && !ptr.data.equals(item)){
            prevPtr = ptr;
            ptr = ptr.next;
        }

        if(ptr == null){
            throw new RuntimeException("Elemento não encontrado");
        }

        if(ptr ==head){
            head = ptr.next;
        }else{
            prevPtr.next = ptr.next;
        }

        if(ptr == tail){
            tail = prevPtr;
        }
    }

    public boolean contem(T item){
        Element ptr = head;

        while(ptr != null){
            if(ptr.data.equals(item)){
                return true;
            }
            ptr = ptr.next;
        }
        return false;
    }

    public int tamanho(){
        int count = 0;
        Element ptr = head;
        
        while(ptr != null){
            count++;
            ptr = ptr.next;
        }
        return count;
    }
    
}
/* REFLEXÃO FINAL:
 * 
 * 1)Por meio da utilização do tail é possível acessar mais rapidamente o  último elemento da lista
 * evitando a necessidade de percorrer toda a lista até chegar no final, isso facilita também na inserção de métodos como
 * o "inseriFim()" pois assim é possível inserir um novo elemento mais facilmente.
 * 
 * 2)Com o uso da variável tail fica bem mais fácil para poder inserir um novo elemento no final da lista , haja vista que 
 * tendo essa variável você tem acesso mais facilmente ao último elemento da lista e não precisa percorrer toda a lista, assim 
 * para inserir no final sem o tail a complexidade é o(n) onde n representa a quantidade de elementos presentes na lista, já com o tail
 * a complexidade é o(1), ou seja é uma complexidade constante já que vc tem acesso ao último elemento da lista e não precisa percorrer tudo.
 * 
 * 3)Dentre algumas diferenças podemos citar, o vetor armazena os dados de forma contígua(tudo junto), por exemplo quando vc cria
 * um vetor de tamanho x, ele vai procurar na memória um espaço livre que caiba todos os elementos do vetor um após o outro, isso por um
 * lado é bom pois possibilita que eles possam ser acessados mais rapidamente, tipo array[3], mas por outro lado, uma vez criado não é possivel
 * modificar o tamanho de um vetor e caso seja necessário mudá-lo será necessário criar outro vetor o que demandaria mais umm procedimento
 * já no caso da lista não, os elementos dela ficam espalhados na memória junto com um ponteiro que aponta o endereço do próximo elemento, assim
 * caso necessário remover algum elemento a gente pode simplesmente isolá-lo(no caso não deixar nenhum elemento referenciando ou chamando ele) e assim
 * o garbage collector irá deletá-lo. E caso necessário a inserção de um novo elemento basta que coloque algum ponteiro pra apontar pra ele e ele estará na lista.
 * 
 * 
 * DESAFIO CONCEITUAL:
 * 
 * Com o uso do tail não precisa percorrer a lista toda, isso facilita por exemplo pra poder inserir novos elementos no final, ajudando no armazenamento de dados
 * e reduzindo a complexidade do algoritmo.
 */

