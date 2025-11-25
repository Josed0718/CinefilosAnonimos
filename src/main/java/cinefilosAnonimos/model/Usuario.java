package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

/**
 * Representa a un usuario dentro del sistema Cinéfilos Anónimos.
 * 
 * <p>El usuario puede:
 * <ul>
 *     <li>tener uno o varios {@link Rol roles}</li>
 *     <li>realizar {@link Comentario comentarios} en películas</li>
 *     <li>poner {@link Calificacion calificaciones}</li>
 *     <li>dar likes a comentarios mediante {@link LikeComentario}</li>
 * </ul>
 * 
 * <p>Esta entidad se utiliza en:
 * <ul>
 *     <li>Autenticación y autorización (Spring Security)</li>
 *     <li>Relación con películas a través de calificaciones y comentarios</li>
 *     <li>Perfiles de usuario y rangos</li>
 * </ul>
 *
 * @see Rol
 * @see Comentario
 * @see Calificacion
 * @see LikeComentario
 */
@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    /**
     * Identificador único del usuario.
     * 
     * <p>Autogenerado mediante estrategia {@code IDENTITY},
     * lo que delega la generación al motor de la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre visible del usuario (nickname).
     * <p>No puede ser nulo.
     */
    @Column(nullable = false)
    private String nombre;

    /**
     * Contraseña encriptada del usuario.
     * 
     * <p>Se almacena cifrada con BCrypt desde el servicio de seguridad.
     * Nunca debe guardarse en texto plano.
     */
    @Column(nullable = false)
    private String password;

    /**
     * URL de la foto de perfil del usuario.
     * 
     * <p>Puede apuntar a un archivo local, un CDN o una imagen remota.
     * Se utiliza en la vista del perfil y en comentarios.
     */
    private String fotoPerfilURL;

    /**
     * Rango o nivel del usuario dentro de la plataforma.
     * 
     * <p>Ejemplos:
     * <ul>
     *     <li>"Novato"</li>
     *     <li>"Crítico"</li>
     *     <li>"Veterano"</li>
     * </ul>
     * <p>No afecta permisos, solo es una etiqueta informativa.
     */
    private String rango;

    /**
     * Roles asignados al usuario.
     * 
     * <p>Se cargan inmediatamente por ser {@code FetchType.EAGER},
     * lo cual es importante para la autenticación con Spring Security.
     *
     * <p>Ejemplos:
     * <ul>
     *     <li>{@code ROLE_USER}</li>
     *     <li>{@code ROLE_ADMIN}</li>
     * </ul>
     *
     * @see Rol
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "usuario_rol",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Collection<Rol> roles = new ArrayList<>();

    /**
     * Lista de comentarios escritos por el usuario.
     *
     * <p>La relación es bidireccional a través del campo
     * {@link Comentario#usuario} en la entidad Comentario.
     *
     * <p>Se eliminan en cascada si el usuario es eliminado.
     */
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Collection<Comentario> comentarios = new ArrayList<>();

    /**
     * Calificaciones que el usuario ha dado a distintas películas.
     * 
     * <p>Relacionada con {@link Calificacion#usuario}.
     * Se elimina en cascada con el usuario.
     */
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Collection<Calificacion> calificaciones = new ArrayList<>();

    /**
     * Likes realizados por el usuario sobre comentarios.
     *
     * <p>Relacionada con {@link LikeComentario#usuario}.
     * Se eliminan todos los likes si el usuario se elimina.
     */    
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private Collection<LikeComentario> likes = new ArrayList<>();
}
