package pilha;

import java.util.EmptyStackException;

public class PilhaInteiros {
    private No topo;
    private int tamanho;

    public PilhaInteiros() {
        this.topo = null;
        this.tamanho = 0;
    }

    public void push(int valor) {
        No novoNo = new No(valor);
        novoNo.proximo = topo; // O novo nó aponta para o antigo topo
        topo = novoNo;         // O novo nó se torna o topo
        tamanho++;
    }

    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        int valor = topo.dado;
        topo = topo.proximo; // O topo se move para o próximo nó
        tamanho--;
        return valor;
    }

    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return topo.dado;
    }

    public boolean isEmpty() {
        return topo == null;
    }

    public int size() {
        return tamanho;
    }
}