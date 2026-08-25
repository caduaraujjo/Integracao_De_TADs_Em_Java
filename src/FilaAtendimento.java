import java.util.ArrayDeque;
import java.util.Queue;

public class FilaAtendimento {

    public void entraNaFila(Queue<String> fila, String cliente) {
        //o metodo offer() insere no final
        fila.offer(cliente);
    }

    public void exibeProximoDaFila(Queue<String> fila) {
        //peek() olha o elemento do início, sem remover
        System.out.println("Próximo da fila: " + fila.peek());
    }

    public void atendeProximo(Queue<String> fila) {
        //poll() remove e retorna o elemento do início
        System.out.println("Atendimento do cliente " + fila.poll() + " concluido.");
    }

    public void exibeFila(Queue<String> fila) {
        for (String a : fila) {
            System.out.println(a);
        }
    }
}
