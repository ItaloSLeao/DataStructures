package search_tree.balanced_avl;

public class AVL<T> extends Node<T> { //O no de uma arvore avl estende as funcionalidades de um no uma arvore binaria de busca, com implementacoes adaptadas
  private int fatorBalanceamento = 0; //Atributo para representar o fator de balanceamento do no, criterio de equilibrio das arvores avl
  //Construtor da classe
  public AVL(T d) {
    super(d); //Chamada do construtor de node
    fatorBalanceamento = 0; //Inicializacao do campo de balanceamento, como sempre 0
  }

  @Override //Sobrescricao do getter do filho direito de node
  public AVL<T> getFilhoDir() {
    return (AVL<T>) super.getFilhoDir(); //Conversao do retorno do metodo de super para avl
  }

  @Override //Sobrescicao do getter do filho esquerdo de node
  public AVL<T> getFilhoEsq() {
    return (AVL<T>) super.getFilhoEsq(); //Conversao do retorno do metodo de super para avl
  }

  public int getFatorBalanceamento() { //Getter de retorno do fator de balanceamento
    fatorBalanceamento = calcularFatorBalanceamento(); //Atribui ao campo de balanceamento o valor calculado em calcularFatorBalanceamento
    return fatorBalanceamento; //Retorna o fator de balanceamento
  }

  public AVL<T> inserirOrdenado(T d, AVL<T> nodePai) { //Metodo de insercao na arvore avl que retorna o node avl inserido
    AVL<T> balanceado;

    if (d.toString().compareTo(this.getDado().toString()) < 0) { //Se o dado parametrizado for menor, na tabela ascii, do que o dado do node this
      if (this.getFilhoEsq() != null) { //Se o node avl this tiver filho esquerdo
        this.getFilhoEsq().inserirOrdenado(d, this); //Aprofunda-se na arvore e insere ordenado, agora com this como pai
        balanceado = this.verificarBalanceamento(nodePai); //Balanceia a arvore a partir do pai de cada node que o metodo for chamado
        return balanceado; //Retorna o avl balanceado
      } else { //Se nao tiver filho esquerdo de this, ou seja, nulo
        AVL<T> n = new AVL<T>(d); //Instancia um novo node avl
        this.setEsq(n); //Define o filho esquerdo de this como o avl n instanciado
      }
    } else { //Se o dado parametrizado nao for menor do que o dado do node this
      if (this.getFilhoDir() != null) { //Se this tiver filho direito
        this.getFilhoDir().inserirOrdenado(d, this); //Aprofunda-se na arvore e insere ordenado, com this como pai 
        balanceado = this.verificarBalanceamento(nodePai); //Balanceia a arvore avl e retorna o avl balanceado na variavel balanceado
        return balanceado; //Retorna o avl balanceado em balanceado
      } else { //Se this nao tiver filho direito
        AVL<T> n = new AVL<T>(d); //Instancia o node avl com d de parametro
        this.setDir(n); //Define o filho direito de this como n
      }
    }

    return this; //Caso d nao for menor nem maior que o dado de this, entao d = this.getDado() e retorna o proprio no
  }

  public AVL<T> removerNode(T d, AVL<T> nodePai) { //Metodo que realiza a remocao do node 
    int comparacao = d.toString().compareTo(this.getDado().toString()); //Armazena a comparacao de d com o dado de this, de acordo a tabela ascii
    AVL<T> resultado = this; //Node avl aponta para this

    if (comparacao < 0) { //Se d < this.getDado()
      if (this.getFilhoEsq() != null) { //Se o filho esquerdo de this nao for nulo
        this.getFilhoEsq().removerNode(d, this); //Se aprofunda na subarvore esquerda de this, chamando o metodo removerNode no filho esquerdo
        resultado = this.verificarBalanceamento(nodePai); //Realiza o balanceamento e retorna em resultado
        return resultado; //Retorna o resultado avl do balanceamento
      } else { //Se o filho esquerdo for nulo, entao o node com dado d nao existe para ser removido
        return resultado; //Retorna o resultado
      }
    } else if (comparacao > 0) { //Se d > this.getDado()
      if (this.getFilhoDir() != null) { //Se o filho direito de this nao for nulo
        this.getFilhoDir().removerNode(d, this); //Se aprofunda na subarvore direita de this, chamando o metodo removerNode no filho direito
        resultado = this.verificarBalanceamento(nodePai); //Realiza o balanceamento e retorna em resultado
        return resultado; //Retorna o resultado avl do balanceamento
      } else { //Se o filho direito for nulo, entao o node com dado d nao existe para ser removido
        return resultado; //Retorna o resultado
      }
    } else { //Se d == this.getDado(), encontrou o node com dado d
      if (this.getFilhoEsq() == null && this.getFilhoDir() == null) { //Se todos os filhos do node sao nulos
        this.setFilhoNode(nodePai, null); //Define this como nulo
      } else if (this.getFilhoEsq() != null && this.getFilhoDir() == null) { //Se apenas o filho esquerdo nao for nulo
        this.setFilhoNode(nodePai, this.getFilhoEsq()); //Define o filho esquerdo de this no lugar de this, como filho do nodePai
      } else if (this.getFilhoEsq() == null && this.getFilhoDir() != null) { //Se apenas o filho direito nao for nulo
        this.setFilhoNode(nodePai, this.getFilhoDir()); //Define o filho direito de this no lugar de this, como filho do nodePai
      } else if (this.getFilhoEsq() != null && this.getFilhoDir() != null) { //Se ambos os filhos nao forem nulos
        Node<T> menorNodeDir = this.getFilhoDir().NodeComMenorValor(); //menorNodeDir recebe o node com menor valor da subarvore direita de this
        Node<T> paiMenorNodeDir; //Declara paiMenorNodeDir

        if (menorNodeDir != this.getFilhoDir()) { //Se o menorNodeDir nao for o proprio filho direito de this
          paiMenorNodeDir = this.getFilhoDir().encontrarPai(menorNodeDir); //O paiMenorNodeDir recebe o pai encontrado de menorNodeDir
        } else { //Se menorNodeDir for o proprio filho direito de this
          paiMenorNodeDir = this; //O pai de menorNodeDir eh o proprio this
        }

        this.setDado(menorNodeDir.getDado()); //O dado de this agora eh o dado de menorNodeDir, tornando this o "novo menorNodeDir"
        menorNodeDir.setFilhoNode(paiMenorNodeDir, menorNodeDir.getFilhoDir()); //Define o filho direito de menorNodeDir como o filho de paiMenorNodeDir, ou seja, no lugar de menorNodeDir
      }
    }
    return resultado; //Retorna resultado avl
  }

  public AVL<T> encontrarPai(Node<T> node) { //Metodo para encontrar o pai do no
    return (AVL<T>) super.encontrarPai(node); //Retorna a conversao do retorno do metodo de super 
  }

  private int calcularFatorBalanceamento() { //Metodo que calcula o balanceamento do node atual
    int alturaEsq = 0; //Variavel inteira de controle da altura da subarvore esquerda do node atual
    int alturaDir = 0; //Variavel inteira de controle de altura da subarvore direita do node atual
    if (this.getFilhoEsq() != null) { //Se o filho esquerdo de this nao for nulo
      alturaEsq = this.getFilhoEsq().calcularAltura() + 1; //Calcula a altura do filho esquerdo de this e soma 1
    }
    if (this.getFilhoDir() != null) { //Se o filho direito de this nao for nulo
      alturaDir = this.getFilhoDir().calcularAltura() + 1; //Calcula a altura do filho direito de this e soma 1
    }
    fatorBalanceamento = alturaEsq - alturaDir; //O fator de balanceamento eh por definicao, a subtracao das alturas das subarvores esquerda e direita
    return fatorBalanceamento; //Retorna o fator de balanceamento
  }

  private AVL<T> verificarBalanceamento(AVL<T> noPai) { //Metodo para verificar o balanceamento do no a partir do no pai e retornar o metodo balanceado
    int fb = this.calcularFatorBalanceamento(); //Armazena o valor do fator de balanceamento do no atual em fb
    int fb1 = 0; //Inicializa fb1, uma variavel de controle do fb da subarvore em questao, como 0
    if ((fb < -1) || (fb > 1)) { //Se o fb de this for maior que 1 ou menor que -1, isto eh, nao estiver no intervalo -1<= fb <=1, ele esta desbalanceado
      if (fb > 1) { //Se estiver desbalanceado positivamente, ou seja, na subarvore esquerda
        if (this.getFilhoEsq() != null) { //Se o filho esquerdo nao for nulo
          fb1 = this.getFilhoEsq().calcularFatorBalanceamento(); //fb1 recebe o fator de balanceamento do filho esquerdo de this
        }
        if (fb1 < 0) { //Se o fator de balanceamento do filho esquerdo de this for menor que 0 (desbalanceado a direita)
          return this.rotacaoDuplaADireita(noPai); //Faz uma rotacao dupla a direita de this e do pai de this, sendo uma rotacao simples a esquerda seguida de outra simples a direita
        } else { //Se o fb do filho esquerdo de this for igual a 0 ou maior (balanceado ou desbalanceado a esquerda)
          return this.rotacaoADireita(noPai); //Rotaciona this e o pai de this a direita
        }
      } else { //Se estiver desbalanceado negativamente, ou seja, na subarvore direita
        fb1 = 0; //Atribui 0 a fb1
        if (this.getFilhoDir() != null) { //Se o filho direito de this nao for nulo
          fb1 = this.getFilhoDir().calcularFatorBalanceamento(); //fb1 recebe o fator de balanceamento do filho direito de this
        }
        if (fb1 > 0) { //Se o fator de balanceamento do filho direito de this for maior que 0 (desbalanceado a esquerda)
          return this.rotacaoDuplaAEsquerda(noPai); //Rotaciona duplamente a esquerda de this e o pai de this, isto eh, simples a direita seguido de simples a esquerda
        } else { //Se o fb do filho direito de this for igual a 0 ou menor (balanceado ou desbalanceado a direita)
          return this.rotacaoAEsquerda(noPai); //Rotaciona this e o pai de this a esquerda
        }
      }
    }
    return this; //Se nao houver desbalanceamento em this, entao retorna o node
  }

  private AVL<T> rotacaoAEsquerda(AVL<T> noPaiDeA) { //Metodo que faz a rotacao do node a esquerda
    AVL<T> novaRaizB = this.getFilhoDir(); //novaRaizB recebe o filho direito de this
    AVL<T> tempA = this; //Variavel tempA recebe this
    if (novaRaizB != null) { //Se o filho direito de this nao for nulo
      this.setFilhoNode(noPaiDeA, novaRaizB); //Define o filho do node pai de a (consequentemente de this tambem) como o filho direito de this (novaRaizB)
      tempA.setDir(novaRaizB.getFilhoEsq()); //Define o filho direito de this agora como o filho esquerdo de novaRaizB
      novaRaizB.setEsq(tempA); //E o filho esquerdo de novaRaizB passa a ser o this inicial (tempA)
    }
    return novaRaizB; //Retorna o node novaRaizB "no lugar" de this, agora apos a rotacao
  }

  private AVL<T> rotacaoADireita(AVL<T> noPaiDeA) { //Metodo que faz a rotacao do node a direita
    AVL<T> novaRaizB = this.getFilhoEsq(); //novaRaizB recebe o filho esquerdo de this
    AVL<T> tempA = this; //Variavel tempA recebe this
    if (novaRaizB != null) { //Se o filho esquerdo de this nao for nulo
      this.setFilhoNode(noPaiDeA, novaRaizB); //Define o filho do node pai de a (consequentemente de this tambem) como o filho esquerdo de this (novaRaizB)
      tempA.setEsq(novaRaizB.getFilhoDir()); //Define o filho esquerdo de this agora como o filho direito de novaRaizB
      novaRaizB.setDir(tempA); //E o filho direito de novaRaizB passa a ser o this inicial (tempA)
    }
    return novaRaizB; //Retorna o node novaRaizB "no lugar" de this, agora apos a rotacao
  }

  private AVL<T> rotacaoDuplaAEsquerda(AVL<T> nopaideA) { //Metodo que realiza a rotacao dupla a esquerda do node
    this.getFilhoDir().rotacaoADireita(this); //Chama o metodo de rotacao a direita
    return this.rotacaoAEsquerda(nopaideA); //Chama o metodo de rotacao a esquerda e retorna o avl rotacionado
  }

  private AVL<T> rotacaoDuplaADireita(AVL<T> nopaideA) { //Metodo que realiza a rotacao dupla a direita do node
    this.getFilhoEsq().rotacaoAEsquerda(this); //Chama o metodo de rotacao a esquerda
    return this.rotacaoADireita(nopaideA); //Chama o metodo de rotacao a direita e retorna o avl rotacionado
  }
}
