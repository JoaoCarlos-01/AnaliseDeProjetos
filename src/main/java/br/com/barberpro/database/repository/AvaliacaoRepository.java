package br.com.barberpro.database.repository;

import br.com.barberpro.database.model.Avaliacao;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
  Optional<Avaliacao> findByAgendamento_Id(Long agendamentoId);

  Optional<Avaliacao> findByAgendamento_TokenAcesso(String tokenAcesso);

  boolean existsByAgendamento_Id(Long agendamentoId);
}
