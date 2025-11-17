package poly.edu.config;

import java.util.stream.Stream;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe) {
        String pass = pe.encode("123");

        UserDetails user1 = User.withUsername("user@gmail.com").password(pass).roles("USER").build();
        UserDetails user2 = User.withUsername("admin@gmail.com").password(pass).roles("ADMIN").build();
        UserDetails user3 = User.withUsername("both@gmail.com").password(pass).roles("ADMIN", "USER").build();

        return new InMemoryUserDetailsManager(user1, user2, user3);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(config -> config.disable()).cors(config -> config.disable());

        http.authorizeHttpRequests(config -> {
            config.requestMatchers("/poly/**").authenticated();
            config.anyRequest().permitAll();
        });

        http.formLogin(config -> {
            config.loginPage("/login/form");
            config.loginProcessingUrl("/login/check");
            config.defaultSuccessUrl("/login/success");
            config.failureUrl("/login/failure");
            config.usernameParameter("username");
            config.passwordParameter("password");
            config.permitAll();
        });

        http.rememberMe(config -> {
            config.tokenValiditySeconds(3 * 24 * 60 * 60);
            config.rememberMeParameter("remember-me");
        });

        http.logout(config -> {
            config.logoutUrl("/logout");
            config.logoutSuccessUrl("/login/exit");
            config.deleteCookies("remember-me");
            config.clearAuthentication(true);
            config.invalidateHttpSession(true);
        });

        return http.build();
    }
}