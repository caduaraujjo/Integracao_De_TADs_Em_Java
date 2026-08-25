import enities.Usuario;

void main() {

    List<Usuario> usuarios = new ArrayList<>();
    CadastroUsuarios cadastro = new CadastroUsuarios();
    Usuario usuario1 = new Usuario("Carlos Eduardo", "cadu@gmail.com", 22);
    Usuario usuario2 = new Usuario("Maria Eduarda", "duda@gmail.com", 21);
    Usuario usuario3 = new Usuario("Roberto Ferreira", "roberto@gmail.com", 62);
    Usuario usuario4 = new Usuario("Wanilza Silva ", "wanilza@gmail.com", 58);
    Usuario usuario5 = new Usuario("Gabriel Paes", "gabriel@gmail.com", 26);

    cadastro.adicionaUsuario(usuarios, usuario1);
    cadastro.adicionaUsuario(usuarios, usuario2);
    cadastro.adicionaUsuario(usuarios, usuario3);
    cadastro.adicionaUsuario(usuarios, usuario4);
    cadastro.adicionaUsuario(usuarios, usuario5);

    cadastro.exibeUsuarios(usuarios);

    cadastro.removeUsuarios(usuarios, usuario1);
    System.out.println("----------------------------------------------------------------------------------------");
    System.out.println("Lista de usuários após a remocao: ");
    cadastro.exibeUsuarios(usuarios);

    System.out.println("----------------------------------------------------------------------------------------");
    cadastro.informaTotalDeUsuarios(usuarios);

    // Pilhas:

    Deque<String> acoes = new ArrayDeque<>();
    RegistroAcoes registroAcoes = new RegistroAcoes();

    System.out.println("------------------------------------------//----------------------------------------------");
    System.out.println("Pilhas: ");
    registroAcoes.registraAcao(acoes, "Usuário cadastrado");
    registroAcoes.registraAcao(acoes, "Usuário removido");
    registroAcoes.registraAcao(acoes, "Atendimento iniciado");

    registroAcoes.exibeAcoes(acoes);

    System.out.println("----------------------------------------------------------------------------------------");
    System.out.println("Exibe ultima acao realizada: ");
    registroAcoes.exibeUltimaAcao(acoes);

    System.out.println("----------------------------------------------------------------------------------------");
    System.out.println("Remove ultima acao: ");
    registroAcoes.removeUltimaAcao(acoes);
    registroAcoes.exibeAcoes(acoes);

    // Filas:

    Queue<String> fila = new ArrayDeque<>();
    FilaAtendimento atendimento = new FilaAtendimento();

    System.out.println("------------------------------------------//----------------------------------------------");
    System.out.println("Filas: ");
    atendimento.entraNaFila(fila, "Cadu");
    atendimento.entraNaFila(fila, "Duda");
    atendimento.entraNaFila(fila, "Gabriel");
    atendimento.entraNaFila(fila, "Sara");

    System.out.println("Fila inicial: ");
    atendimento.exibeFila(fila);

    System.out.println("----------------------------------------------------------------------------------------");
    System.out.println("Próximo a ser atendido: ");
    atendimento.exibeProximoDaFila(fila);

    System.out.println("----------------------------------------------------------------------------------------");
    atendimento.atendeProximo(fila);

    System.out.println("----------------------------------------------------------------------------------------");
    System.out.println("Fila atualizada: ");
    atendimento.exibeFila(fila);

}
