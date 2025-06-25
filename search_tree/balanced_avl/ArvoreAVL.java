package search_tree.balanced_avl;

public class ArvoreAVL<T> extends BinarySearchTree<T> { //A arvore avl eh uma extensao da arvore binaria de busca

  //Construtor da classe da arvore avl
  public ArvoreAVL(AVL<T> r) {
    super(r); //Chamada do construtor da arvore binaria de busca com parametro avl para a raiz
  }

  //Construtor da classe da arvore avl
  public ArvoreAVL(T valor) { //Construtor da classe da arvore avl
    super(new AVL<T>(valor)); //Chamada do construtor da arvore binaria de busca com parametro tipado para instanciacao da raiz avl
  }

  public AVL<T> getRaiz() { //Getter da raiz da arvore
    return (AVL<T>) super.getRaiz(); //Retorna a raiz da arvire binaria de busca convertida para avl
  }

  public void setRaiz(AVL<T> novaraiz) { //Setter da raiz da arvore
    super.setRaiz(novaraiz); //Define a raiz da arvore com um parametro avl
  }

  public void insereOrdenado(T dado) { //Insere um node com dado d na arvore avl
    AVL<T> raiz = this.getRaiz(); //A raiz recebe getRaiz() da arvore na forma de node avl, se for usada a raiz da classe mae, ela estara na forma node e nao tera o balanceamento
    raiz = raiz.inserirOrdenado(dado, null); //Faz a insercao do node de dado d na arvore pela raiz avl
  }

  public static void main(String[] args) {
    ArvoreAVL<String> futebolBrasileiro = new ArvoreAVL<String>("Corinthians"); //Criacao do no com raiz no Corinthians
    futebolBrasileiro.insereOrdenado("Mundial 2000");
    futebolBrasileiro.insereOrdenado("Bi-Mundial 2012");
    futebolBrasileiro.insereOrdenado("Itaquera");

    /* A ARVORE NO MOMENTO EH:
     * raiz = corinthians
     * raiz.filhoEsq = bi mundial 2012
     * raiz.filhoDir = mundial 2000
     * mundial2000.filhoEsq = itaquera
    */

    futebolBrasileiro.insereOrdenado("Freddy Rincón"); //Apos a insercao de freddy rincon, freddy eh menor que itaquera e gera desbalanceamento em mundial 2000 para a esquerda
    //Mundial 2000 e itaquera sao rotacionados a direita, entao, itaquera vira o filhoDir de Corinthians e mundial 2000 o filhoDir de itaquera

    /* A ARVORE NO MOMENTO EH:
     * raiz = corinthians
     * raiz.filhoEsq = bi mundial 2012
     * raiz.filhoDir = itaquera
     * itaquera.filhoEsq = freddy rincon
     * itaquera.filhoDir = mundial 2000
    */

    System.out.println("AQUI ESTA A RAIZ DO FUTEBOL BRASILEIRO: " + futebolBrasileiro.getRaiz().getDado());
    System.out.println("\nIMPRESSAO EM PRE ORDEM:"); //Impressao da arvore em pre ordem
    futebolBrasileiro.imprimirPreOrdem();
    System.out.println("\n\nIMPRESSAO EM ORDEM:"); //Impressao da arvore em ordem
    futebolBrasileiro.imprimirInOrdem();
    System.out.println("\n\nIMPRESSAO EM POS ORDEM:"); //Impressao da arvore em pos ordem
    futebolBrasileiro.imprimirPosOrdem();
    System.out.println("\n\nIMPRIMIR EM LARGURA:"); //Impressao da arvore em largura
    futebolBrasileiro.imprimirEmLargura();
  }
}
