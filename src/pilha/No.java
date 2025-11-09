package pilha;


class No {
    int dado;
    No proximo; // Ponteiro para o próximo nó

    public No(int dado) {
        this.dado = dado;
        this.proximo = null;
    }
}