package ProjetoCardapio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ProjetoCardapio.model.Papel;

public interface PapelRepository extends JpaRepository<Papel, Long> {
    Papel findByNome(String nome);
}
