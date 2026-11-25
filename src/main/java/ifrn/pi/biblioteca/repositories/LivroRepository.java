package ifrn.pi.biblioteca.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ifrn.pi.biblioteca.models.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);
    List<Livro> findByDisponivelTrue();
}