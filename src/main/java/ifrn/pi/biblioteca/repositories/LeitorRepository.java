package ifrn.pi.biblioteca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ifrn.pi.biblioteca.models.Leitor;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {
}