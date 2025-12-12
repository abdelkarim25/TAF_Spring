package com.example.TAF_Spring.Security;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@AllArgsConstructor
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
    private final PasswordEncoder passwordEncoder;

    @Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
        return new InMemoryUserDetailsManager(
                User.withUsername("user1").password(passwordEncoder.encode("1234")).roles("USER").build(),
                User.withUsername("user2").password(passwordEncoder.encode("1234")).roles("USER").build(),
                User.withUsername("admin").password(passwordEncoder.encode("1234")).roles("USER","ADMIN").build()
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        //httpSecurity.formLogin(); deprecated car j'utilise spring boot 3.4.12 o cote de springsecurity6
        //httpSecurity.authorizeHttpRequests().requestMatchers("/user/**").hasRole("USER"); aussi
        //httpSecurity.formLogin(Customizer.withDefaults()); formulaire de spring
        httpSecurity.formLogin(fLogin -> fLogin.loginPage("/login").defaultSuccessUrl("/").permitAll());
        //httpSecurity.authorizeHttpRequests(authWebjars -> authWebjars.requestMatchers("/webjars/**","/h2-console/**").permitAll());
        //httpSecurity.authorizeHttpRequests(auth -> auth.requestMatchers("/user/**").hasRole("USER"));
        //httpSecurity.authorizeHttpRequests(auth -> auth.requestMatchers("/admin/**").hasRole("ADMIN"));
        httpSecurity.authorizeHttpRequests(authr -> authr.anyRequest().authenticated());
        httpSecurity.exceptionHandling(exHand -> exHand.accessDeniedPage("/notAuthorized"));
        return httpSecurity.build();
    }

}
