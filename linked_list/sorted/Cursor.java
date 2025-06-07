package linked_list.sorted;

public interface Cursor {
  Object getDado();
  void inserirAntes(Object o);
  void inserirDepois(Object o);
  void remover();
}