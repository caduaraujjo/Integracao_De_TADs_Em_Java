import java.util.ArrayDeque;
import java.util.Deque;

public class RegistroAcoes {

    public void registraAcao(Deque<String> acoes, String acao) {
        acoes.push(acao);
    }

    public void exibeUltimaAcao(Deque<String> acoes) {
        System.out.println(acoes.peek());
    }

    public void removeUltimaAcao(Deque<String> acoes) {
        acoes.pop();
    }

    public void exibeAcoes(Deque<String> acoes) {
        for (String a : acoes) {
            System.out.println(a);
        }
    }
}
