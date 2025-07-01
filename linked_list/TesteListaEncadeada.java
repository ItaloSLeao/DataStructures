import javax.swing.JOptionPane;

public class TesteListaEncadeada{

    
    public static String menu(){
        return "O que você deseja fazer?" +
        "\n[1] Verificar se a lista está vazia" +
        "\n[2] Inserir novo elemento no inicio da lista"+
        "\n[3] Inserir novo elemento no final da lista"+
        "\n[4] Imprimir elementos da lista" +
        "\n[5] Remover elemento da lista" +
        "\n[6] Verificar se um elemento está contido na lista"+
        "\n[7] Obter tamanho da lista" +
        "\n[0] Sair";
    }
    
    public static void main(String []args){
        ListaEncadeada lista = new ListaEncadeada();
        int opcao = -1;
        while(opcao != 0){
            try{
                opcao = Integer.parseInt(JOptionPane.showInputDialog(menu()));
            }catch(Exception e){
                JOptionPane.showMessageDialog(null,"Digite um número válido!");
                opcao = -1;
            }
            if(opcao != -1){
                escolha(opcao, lista);
            }
            
        }
    }
    
    public static void escolha(int opcao, ListaEncadeada lista){
        switch(opcao){
            case 1:
            JOptionPane.showMessageDialog(null, lista.estaVazia() ? "Está vazia":"Não está vazia");
                break;
            case 2:
                lista.inserirInicio(JOptionPane.showInputDialog("Qual item deseja inserir?"));
                break;
            case 3:
                lista.inserirFim(JOptionPane.showInputDialog("Qual item deseja inserir?"));
                break;
            case 4:
                lista.imprimir();
                break;
            case 5:
                try{
                    lista.extrair(JOptionPane.showInputDialog("Qual item você deseja remover?"));
                }catch(RuntimeException e){
                    JOptionPane.showMessageDialog(null, e.getMessage());
                }
                break;
            case 6:
                boolean estaContido = lista.contem(JOptionPane.showInputDialog("Qual o elemento?"));
                JOptionPane.showMessageDialog(null, estaContido);
                break;
            case 7:
                JOptionPane.showMessageDialog(null,"A lista contém: " + lista.tamanho() + " elementos.");
                break;
            case 0:
                JOptionPane.showMessageDialog(null,"Saindo...");
                break;
            default:
                JOptionPane.showMessageDialog(null,"Opção inválida...");
        }
    }
}

