package backend_java.localhost.model;

import jakarta.persistence.*;

@Entity // Esto le dice a Neon: "Crea una tabla basada en esta clase"
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;
    
    private String password;

    // Getters y Setters: Necesarios para que Java mueva los datos
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}