import enities.Usuario;

import java.util.*;

public class CadastroUsuarios {

    public void adicionaUsuario(List<Usuario> usuarios, Usuario usuario) {
        usuarios.add(usuario);
    }

    public void exibeUsuarios(List<Usuario> usuarios) {
        for (Usuario u : usuarios) {
            System.out.print(u);
        }
    }

    public void removeUsuarios(List<Usuario> usuarios, Usuario usuario) {
        usuarios.remove(usuario);
    }

    public void informaTotalDeUsuarios(List<Usuario> usuarios) {
        System.out.println("A quantidade total de usuários é: " + usuarios.size());
    }
}
