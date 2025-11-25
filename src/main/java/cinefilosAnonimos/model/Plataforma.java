package cinefilosAnonimos.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad que representa una plataforma de streaming o servicio donde una película
 * puede estar disponible (por ejemplo Netflix, Amazon Prime, Disney+, etc.).
 *
 * Tabla: <strong>plataforma</strong>
 *
 * Relación principal:
 * <ul>
 *     <li>Forma parte de una relación muchos-a-muchos con {@link Pelicula}.</li>
 * </ul>
 *
 * Campos:
 * <ul>
 *     <li><b>nombre</b>: Nombre único de la plataforma. Obligatorio.</li>
 *     <li><b>logoUrl</b>: URL del logo o imagen asociada.</li>
 *     <li><b>websiteUrl</b>: Sitio web oficial de la plataforma.</li>
 * </ul>
 *
 * Autor: José David García Campos
 */
@Entity
@Table(name = "plataforma")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plataforma {

    /** Identificador único de la plataforma */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre de la plataforma (único y obligatorio) */
    @Column(nullable = false, unique = true)
    private String nombre;

    /** URL del logo oficial de la plataforma */
    private String logoUrl;

    /** URL del sitio web oficial de la plataforma */
    private String websiteUrl;
}

