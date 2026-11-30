package ifrn.pi.biblioteca.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ifrn.pi.biblioteca.models.Leitor;
import ifrn.pi.biblioteca.models.Perfil;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {

    Optional<Leitor> findByEmail(String email);

    boolean existsByPerfil(Perfil perfil);
}