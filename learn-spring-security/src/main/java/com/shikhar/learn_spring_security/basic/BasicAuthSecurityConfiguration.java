package com.shikhar.learn_spring_security.basic;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableMethodSecurity(jsr250Enabled = true)
public class BasicAuthSecurityConfiguration {
    
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(
                                    auth ->
                                        auth//.requestMatchers("/h2-console/**").permitAll()
                                            .requestMatchers("/users").hasRole("USER")
                                            .requestMatchers("/admin/**").hasRole("ADMIN")
                                            .anyRequest().authenticated()
                                );
        http.sessionManagement(
                                session ->
                                    session.sessionCreationPolicy(
                                                                SessionCreationPolicy.STATELESS
                                                            )
                            );
        // http.formLogin(null);
        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrfCustomise -> csrfCustomise.disable());
        http.headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));
        return http.build();
    }

    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer(){
            public void addCorsMappings(CorsRegistry registry){
                registry.addMapping("/**")
                    .allowedMethods("*")
                    .allowedOrigins("http://localhost:3000");
            }
        };
    }

    // @Bean
    // public UserDetailsService userDetailsService(){
    //     var user=User.withUsername("ss")
    //         .password("{noop}1234")
    //         .roles("USER")
    //         .build();

    //     var user1=User.withUsername("ss1")
    //         .password("{noop}12345")
    //         .roles("ADMIN")
    //         .build();

    //     return new InMemoryUserDetailsManager(user,user1);
    // }

    @Bean
    public DataSource dataSource(){
        return new EmbeddedDatabaseBuilder()
        .setType(EmbeddedDatabaseType.H2)
        .addScript(JdbcDaoImpl.DEFAULT_USER_SCHEMA_DDL_LOCATION)
        .build();
    }


     @Bean
    public UserDetailsService userDetailsService(DataSource ds){
        var user=User.withUsername("ss")
            //.password("{noop}1234")
            .password(passwordEncoder().encode("1234"))
            .roles("USER")
            .build();

        var user1=User.withUsername("ss1")
            .password(passwordEncoder().encode("12345"))
            .roles("ADMIN")
            .build();

        var jdbcUserDetailsManager=new JdbcUserDetailsManager(ds);
        jdbcUserDetailsManager.createUser(user);
        jdbcUserDetailsManager.createUser(user1);
        return jdbcUserDetailsManager;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
