package backend_java.localhost.repository;

import backend_java.localhost.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByEmailUsuario(String emailUsuario);
}