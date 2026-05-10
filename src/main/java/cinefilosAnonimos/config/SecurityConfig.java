package cinefilosAnonimos.config;

import cinefilosAnonimos.service.SecurityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración principal de Spring Security para la aplicación. Se encarga de
 * registrar el proveedor de autenticación, el encoder de contraseñas, el manejo
 * de sesiones, rutas públicas, inicio de sesión y control de roles.
 *
 * <p>
 * Clases relacionadas:
 * </p>
 * <ul>
 * <li>{@link SecurityService} – Servicio que carga usuarios desde la base de
 * datos.</li>
 * <li>{@link DaoAuthenticationProvider} – Proveedor que usa el
 * SecurityService.</li>
 * <li>{@link PasswordEncoder} – Encoder usado para validar contraseñas.</li>
 * <li>{@link SecurityFilterChain} – Define las reglas de seguridad
 * (autorización).</li>
 * <li>{@link AuthenticationManager} – Orquestador de la autenticación.</li>
 * </ul>
 *
 * @author José David García Campos
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private SecurityService securityService;

	/**
	 * Crea el codificador de contraseñas usado por el proveedor de autenticación.
	 *
	 * @return una instancia de {@link BCryptPasswordEncoder}
	 * @see SecurityService
	 * @see DaoAuthenticationProvider
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * Configura el proveedor de autenticación que utiliza el
	 * {@link SecurityService} para cargar usuarios y compara contraseñas usando el
	 * {@link PasswordEncoder}.
	 *
	 * @return un objeto {@link DaoAuthenticationProvider} configurado
	 * @see SecurityService
	 */
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(securityService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}

	/**
	 * Registra el {@link DaoAuthenticationProvider} en el AuthenticationManager de
	 * Spring.
	 *
	 * @param http configuración de seguridad HTTP
	 * @return una instancia de {@link AuthenticationManager}
	 * @throws Exception en caso de configuración inválida
	 */
	@Bean
	public AuthenticationManager authManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder auth = http.getSharedObject(AuthenticationManagerBuilder.class);

		auth.authenticationProvider(authenticationProvider());

		return auth.build();
	}

	/**
	 * Define la cadena de filtros de Spring Security donde se especifican:
	 * <ul>
	 * <li>Rutas públicas y protegidas</li>
	 * <li>Roles requeridos para cada área</li>
	 * <li>Inicio de sesión personalizado</li>
	 * <li>Redirecciones según rol</li>
	 * <li>Logout</li>
	 * <li>Página de acceso denegado</li>
	 * </ul>
	 *
	 * @param http configuración HTTP
	 * @return una instancia de {@link SecurityFilterChain}
	 * @throws Exception en caso de errores de configuración
	 * @see SecurityService
	 */
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
				.requestMatchers("/login", "/registro", "/css/**", "/img/**", "/pelicula", "/", "/nosotros", "/403", "/{id}")
				.permitAll().requestMatchers("/admin/**").hasRole("ADMIN").requestMatchers("/usuario/**")
				.hasRole("USUARIO").anyRequest().authenticated())

				.formLogin(form -> form.loginPage("/login").loginProcessingUrl("/login")
						.successHandler((request, response, authentication) -> {

							String rol = authentication.getAuthorities().iterator().next().getAuthority();

							if (rol.equals("ROLE_ADMIN")) {
								response.sendRedirect("/admin/peliculas");
							} else if (rol.equals("ROLE_USUARIO")) {
								response.sendRedirect("usuario/peliculas");
							} else {
								response.sendRedirect("/peliculasPublic");
							}
						}).failureUrl("/login?error").permitAll())

				.logout(logout -> logout.logoutUrl("/logout").invalidateHttpSession(true).clearAuthentication(true)
						.deleteCookies("JSESSIONID").logoutSuccessUrl("/login?logout").permitAll())
				.exceptionHandling(exception -> exception.accessDeniedPage("/403"));

		return http.build();
	}
}
