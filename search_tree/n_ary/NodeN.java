package search_tree.n_ary;

@SuppressWarnings("all")

public class NodeN<T> {

  private NodeN<T> p[]; /*Referências para sub-árvores.*/
  private T k[]; /*Valores armazenado no node.*/
  private int n_atual; //Diz o tamanho do vetor k

  public NodeN(int n) {
    n_atual = 0;
    p = new NodeN[n]; //Vetor de n ponteiros
    k = (T[]) new Object[n - 1]; //Tamanho do vetor de valores

  }

  public void inserir(T valor) {
    int index;
    if (this.estaCheio()) { //Se o node tiver menos de 100 elementos usa a busca sequencial
      if (p.length < 100) {
        index = IndiceNodeNPonteiro(valor);
      } else { //Usa a busca binaria
        index = IndiceNodeNPonteiroB(valor);
      }

      if (p[index] != null) { //Verifica se existe ponteiro
        p[index].inserir(valor); //Chama o mesmo algoritmo recursivamente
      } else { //Cria um novo nodeN e apontado pelo ponteiro
        p[index] = new NodeN(this.p.length);
        p[index].insereOrdenadoNOVetor(valor);
      }
    } else {
      insereOrdenadoNOVetor(valor);
    }
  }

  public void remover(T valor) {
    NodeN<T> noden = this.pesquisar(valor);
    if (noden != null) {

    } else {

    }
  }

  protected NodeN<T> pesquisar(T valor) {
     //Encontra o local onde deveria esta o valor a ser pesquisado
    int index = this.buscaBinariaP(valor, 0, this.n_atual - 1);
     //Resolver o bug pesquisa um valor maior de todos em um vetor nao cheio
    if (k[index] == valor) {
      return this;
    } else {
      if (p[index] != null) {
        return p[index].pesquisar(valor);
      } else
        return null; //O valor nao se encontra na minha arvore
    }
  }

  protected boolean estaCheio() {
    return (k.length == n_atual);
  }

  //Retorna o indice do ponteiro baseado no valor
  private int IndiceNodeNPonteiro(T valor) {
    int i = 0;
    int comparacao;
    while (i < k.length) {
       //Compara o valor a pesquisar com cada valor do vetor de conteudo
      comparacao = valor.toString().compareTo(k[i].toString());
      if (comparacao < 0) {
        return i; //i eh o ponteiro a seguir
      } else {
        i++; //Verifica o proximo indice
      }
    }  //Fim do while
    return i; //Retorna o ultimo ponteiro
  }

   //Retorna o indice do ponteiro baseado no valor
  private int IndiceNodeNPonteiroB(T valor) {
    return this.buscaBinariaP(valor, 0, p.length - 1);
  }

  private int buscaBinariaP(T valor_aprocurar, int minvetor, int maxvetor) {

    if (minvetor > maxvetor)
      return minvetor; //Return minvetor
    int meiovetor = (minvetor + maxvetor) / 2;
    int comparacao = valor_aprocurar.toString().compareTo(k[meiovetor].toString());

    if (comparacao > 0) //O valor esta a direita
      return this.buscaBinariaP(valor_aprocurar, meiovetor + 1, maxvetor);
    else if (comparacao < 0) //O valor esta a esquerda
      return this.buscaBinariaP(valor_aprocurar, minvetor, meiovetor - 1);
    else
      return meiovetor + 1; //O ponteiro esta sempre a direita.

  }

  private void insereOrdenadoNOVetor(T valor) {
     //Encontra o local onde deveria estar o valor a ser inserido
    int index = this.buscaBinariaP(valor, 0, this.n_atual - 1);
     //Insere no local
    int i = this.n_atual;
    while (i > index) {
      k[i] = k[i - 1];
      i--;
    }
    k[index] = valor; //Inclui o novo valor
    this.n_atual++;
  }

  public String toString() {
    String res = "";
    for (int i = 0; i < this.n_atual; i++) {
      res = res + k[i].toString() + " ";
    }
    return res;
  }

  protected void imprime() {
    System.out.println(this.toString());
    System.out.println("---");
    for (int i = 0; i <= n_atual; i++) {
      if (this.p[i] != null)
        this.p[i].imprime();
    }
  }

  public static void main(String[] args){
    NodeN<Integer> raiz = new NodeN<>(4);
    for(int i = 0; i < 20; i++){
      raiz.inserir(2*i); //Insere inteiros pares na arvore
    }
    raiz.imprime(); //Imprime os valores da arvore
  }
}