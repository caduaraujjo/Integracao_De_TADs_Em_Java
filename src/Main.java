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

}
