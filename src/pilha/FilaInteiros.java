package pilha;

import java.util.NoSuchElementException;

public class FilaInteiros {
    private No front; // Frente (cabeça) da fila
    private No rear;  // Fim (cauda) da fila
    private int tamanho;

    public FilaInteiros() {
        this.front = null;
        this.rear = null;
        this.tamanho = 0;
    }

    public void enqueue(int valor) {
        No novoNo = new No(valor);
        if (isEmpty()) {
            front = novoNo;
        } else {
            rear.proximo = novoNo; // O antigo rear aponta para o novo nó
        }
        rear = novoNo; // O novo nó se torna o rear
        tamanho++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        int valor = front.dado;
        front = front.proximo; // A frente se move para o próximo nó
        if (front == null) {
            rear = null; // A fila ficou vazia
        }
        tamanho--;
        return valor;
    }

    public int front() {
        if (isEmpty()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        return front.dado;
    }

    public int rear() {
        if (isEmpty()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        return rear.dado;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return tamanho;
    }
}