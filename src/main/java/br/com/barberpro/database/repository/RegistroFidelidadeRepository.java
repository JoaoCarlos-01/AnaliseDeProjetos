package br.com.barberpro.database.repository;

import br.com.barberpro.database.model.RegistroFidelidade;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroFidelidadeRepository extends JpaRepository<RegistroFidelidade, String> {
  Optional<RegistroFidelidade> findByEmailIgnoreCase(String email);
}
