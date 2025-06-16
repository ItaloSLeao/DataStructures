package queue.double_ended_queue;

import queue.exceptions.ContainerCheioException;
import queue.exceptions.ContainerVazioException;

public interface Deque {
    void fazVazia();
    boolean estaVazia();
    Object getPrimeiro() throws ContainerVazioException;
    Object getUltimo() throws ContainerVazioException;
    void enfileirarInicio(Object objeto) throws ContainerCheioException;
    void enfileirarFim(Object objeto) throws ContainerCheioException;
    Object desenfileirarInicio() throws ContainerVazioException;
    Object desenfileirarFim() throws ContainerVazioException;
}