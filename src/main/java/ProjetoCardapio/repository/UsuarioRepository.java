package ProjetoCardapio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ProjetoCardapio.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByMatricula(String matricula);
}
