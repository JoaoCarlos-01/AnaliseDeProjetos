package br.com.barberpro.database.repository;

import br.com.barberpro.database.model.HorarioTrabalho;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioTrabalhoRepository extends JpaRepository<HorarioTrabalho, Long> {
  List<HorarioTrabalho> findAllByBarbeiro_IdOrderByDiaSemanaAsc(Long barbeiroId);

  Optional<HorarioTrabalho> findByBarbeiro_IdAndDiaSemana(Long barbeiroId, int diaSemana);
}
