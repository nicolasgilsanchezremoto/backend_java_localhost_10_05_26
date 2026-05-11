package backend_java.localhost.controller;

import backend_java.localhost.model.Tarea;
import backend_java.localhost.model.Usuario;
import backend_java.localhost.repository.TareaRepository;
import backend_java.localhost.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// ESTA LÍNEA ES LA QUE FALTA PARA QUE "List" NO ESTÉ EN ROJO:
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TareaRepository tareaRepository; // Moví esto aquí arriba por orden

    // 1. REGISTRO
    @PostMapping("/registro")
    public String registrar(@RequestBody Usuario usuario) {
        usuarioRepository.save(usuario);
        return "¡Usuario guardado en Neon exitosamente!";
    }

    // 2. LOGIN
    @PostMapping("/login")
    public String login(@RequestBody Usuario datos) {
        Usuario userEnBD = usuarioRepository.findByEmail(datos.getEmail());
        if (userEnBD != null && userEnBD.getPassword().equals(datos.getPassword())) {
            return "LOGIN EXITOSO: El backend te da acceso.";
        }
        return "ERROR: Credenciales inválidas.";
    }

    // 3. CÁLCULO
    @GetMapping("/calcular/{numero}")
    public String procesarDato(@PathVariable int numero) {
        int resultado = numero * 2; 
        return "El Backend recibió el número " + numero + " y el resultado procesado es: " + resultado;
    }

    // 4. CREAR TAREA
    @PostMapping("/tareas")
    public Tarea crearTarea(@RequestBody Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    // 5. OBTENER TAREAS
    @GetMapping("/tareas/{email}")
    public List<Tarea> obtenerTareas(@PathVariable String email) {
        return tareaRepository.findByEmailUsuario(email);
    }

    // 6. ELIMINAR TAREA
    @DeleteMapping("/tareas/{id}")
    public String eliminarTarea(@PathVariable Long id) {
        tareaRepository.deleteById(id);
        return "Tarea eliminada";
    }
} // <--- ASEGÚRATE DE QUE ESTA LLAVE ESTÉ AL FINAL