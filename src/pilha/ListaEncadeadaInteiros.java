package pilha;

public class ListaEncadeadaInteiros {
    private No cabeca; // head
    private int tamanho;

    public ListaEncadeadaInteiros() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void push(int valor) {
        No novoNo = new No(valor);
        if (cabeca == null) {
            cabeca = novoNo;
        } else {
            No atual = cabeca;
            while (atual.proximo != null) {
                atual = atual.proximo; // Percorre até o último nó
            }
            atual.proximo = novoNo; // Adiciona no final
        }
        tamanho++;
    }

    public int pop() {
        if (cabeca == null) {
            throw new IndexOutOfBoundsException("A lista está vazia.");
        }
        if (cabeca.proximo == null) {
            int valor = cabeca.dado;
            cabeca = null;
            tamanho--;
            return valor;
        }

        No atual = cabeca;
        No anterior = null;
        // Percorre até o penúltimo nó
        while (atual.proximo != null) {
            anterior = atual;
            atual = atual.proximo;
        }

        int valor = atual.dado;
        anterior.proximo = null; // Remove a referência para o último nó
        tamanho--;
        return valor;
    }

    public void insert(int valor, int posicao) {
        if (posicao < 0 || posicao > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + posicao);
        }

        No novoNo = new No(valor);
        if (posicao == 0) {
            novoNo.proximo = cabeca;
            cabeca = novoNo;
        } else {
            No atual = cabeca;
            // Percorre até a posição anterior
            for (int i = 0; i < posicao - 1; i++) {
                atual = atual.proximo;
            }
            // Refazendo os ponteiros (cuidado com órfãos e ciclos!)
            novoNo.proximo = atual.proximo;
            atual.proximo = novoNo;
        }
        tamanho++;
    }

    public int remove(int posicao) {
        if (posicao < 0 || posicao >= tamanho || cabeca == null) {
            throw new IndexOutOfBoundsException("Posição inválida ou lista vazia.");
        }

        int valor;
        if (posicao == 0) {
            valor = cabeca.dado;
            cabeca = cabeca.proximo; // Remove a cabeça
        } else {
            No atual = cabeca;
            // Percorre até o nó anterior ao que será removido
            for (int i = 0; i < posicao - 1; i++) {
                atual = atual.proximo;
            }
            valor = atual.proximo.dado;
            // Refazendo os ponteiros (cuidado com órfãos!)
            atual.proximo = atual.proximo.proximo;
        }
        tamanho--;
        return valor;
    }

    public int elementAt(int indice) {
        if (indice < 0 || indice >= tamanho || cabeca == null) {
            throw new IndexOutOfBoundsException("Índice inválido.");
        }

        No atual = cabeca;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        return atual.dado;
    }

    public String printList() {
        if (cabeca == null) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder("[");
        No atual = cabeca;
        while (atual != null) {
            sb.append(atual.dado);
            if (atual.proximo != null) {
                sb.append(" -> ");
            }
            // Verifica a condição de ciclo (guarda para a sua implementação real)
            // Se houvesse ciclo, este loop nunca terminaria!
            // Para propósitos de *implementação correta*, ele deve terminar.
            atual = atual.proximo;
        }
        sb.append("]");
        return sb.toString();
    }
}