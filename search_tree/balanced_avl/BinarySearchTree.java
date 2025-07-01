package search_tree.balanced_avl;

public class BinarySearchTree <T> {
  Node<T> raiz;

  //Instancia a arvore binaria de busca a partir da instanciacao da raiz da arvore
  public BinarySearchTree(T dado){
    raiz = new Node<T>(dado);
  }

  //Instancia a arvore bin. de busca atribuindo o no passado por parametro a raiz
  public BinarySearchTree(Node<T> r){
    raiz = r;
  }

  //Retorna a raiz da arvore
  public Node<T> getRaiz(){
    return raiz;
  }

  //Redefine a raiz da arvore pelo no passado por parametro
  public void setRaiz(Node<T> novaRaiz){
    raiz = novaRaiz;
  }

  //Insere ordenado na arvore, chamando o metodo inserirOrdenado do node pela raiz
  public void insereOrdenado(T dado){
    raiz.inserirOrdenado(dado);
  }

  //Metodos que fazem a chamada dos metodos de impressao a partir da raiz para imprimir a arvore em:
  public void imprimirPreOrdem(){ //Pos Ordem
    raiz.imprimirPreOrdem();
  }

  public void imprimirInOrdem(){ //In Ordem
    raiz.imprimirInOrdem();
  }

  public void imprimirPosOrdem(){ //Pos Ordem
    raiz.imprimirPosOrdem();
  }

  public void imprimirEmLargura(){ //Largura
    raiz.imprimirEmLargura();
  }
}
