package pilha;

public class TesteEstruturas {
    public static void main(String[] args) {
        System.out.println("--- Teste de Pilha ---");
        PilhaInteiros pilha = new PilhaInteiros();
        pilha.push(1);
        pilha.push(2);
        System.out.println("Pop: " + pilha.pop()); // Deve remover 2

        System.out.println("\n--- Teste de Fila ---");
        FilaInteiros fila = new FilaInteiros();
        fila.enqueue(10);
        fila.enqueue(20);
        System.out.println("Dequeue: " + fila.dequeue()); // Deve remover 10

        System.out.println("\n--- Teste de Lista Encadeada ---");
        ListaEncadeadaInteiros lista = new ListaEncadeadaInteiros();
        lista.insert(5, 0); // [5]
        lista.push(15);    // [5 -> 15]
        lista.insert(10, 1); // [5 -> 10 -> 15]
        System.out.println("Lista: " + lista.printList());
        System.out.println("Elemento no índice 1: " + lista.elementAt(1)); // Deve ser 10
    }
}