package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad que representa un rol dentro del sistema (por ejemplo: ADMIN, USUARIO).
 * 
 * Mapeada a la tabla <strong>rol</strong>, esta clase define únicamente el nombre
 * del rol, el cual debe ser único y obligatorio. Los roles son fundamentales para
 * el sistema de autorización mediante Spring Security.
 *
 * Relacionamientos:
 * <ul>
 *    <li>{@link Usuario}: Cada usuario posee uno o varios roles.</li>
 * </ul>
 *
 * Campos:
 * <ul>
 *     <li><b>nombre</b>: Nombre único del rol dentro del sistema.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "rol")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rol {

    /** Identificador único del rol */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre único del rol (ADMIN, USUARIO, etc.) */
    @Column(nullable = false, unique = true)
    private String nombre;
}
