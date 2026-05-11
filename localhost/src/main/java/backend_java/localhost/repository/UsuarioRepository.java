package backend_java.localhost.repository; // Nota: VS Code a veces duplica nombres, revisa tu ruta

import backend_java.localhost.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Magia de Spring: Busca en Neon por email sin escribir SQL
    Usuario findByEmail(String email);
}