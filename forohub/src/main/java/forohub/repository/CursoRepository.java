package forohub.repository;

import forohub.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    // Puedes añadir métodos personalizados aquí si los necesitas
    // Por ejemplo:
    // Optional<Curso> findByNombre(String nombre);
}
