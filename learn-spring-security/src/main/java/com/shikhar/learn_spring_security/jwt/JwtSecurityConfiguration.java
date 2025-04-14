package com.shikhar.learn_spring_security.jwt;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.util.List;
import java.util.UUID;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.KeySourceException;
import com.nimbusds.jose.jwk.JWKSelector;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

// @Configuration
public class JwtSecurityConfiguration {
    
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(
                                    auth ->
                                        auth//.requestMatchers("/h2-console/**").permitAll()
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
        http.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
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

    @Bean
    public KeyPair keyPair() throws NoSuchAlgorithmException {
         var keyPairGenerator = KeyPairGenerator.getInstance("RSA");
         keyPairGenerator.initialize(2048);
         return keyPairGenerator.generateKeyPair();
    }

    @Bean
    public RSAKey rsaKey(KeyPair keyPair){
        return new RSAKey.Builder((RSAPublicKey)keyPair.getPublic())
        .privateKey(keyPair.getPrivate())
        .keyID(UUID.randomUUID().toString())
        .build();
    }

    public JWKSource<SecurityContext> jwkSource(RSAKey rsaKey){
        var jwkSet= new JWKSet(rsaKey);

        // var jwkSource = new JWKSource(){

        //     @Override
        //     public List get(JWKSelector jwkSelector, SecurityContext context) throws KeySourceException {
        //         return jwkSelector.select(jwkSet);
        //     }
        // };

        return (jwkSelector, context) -> jwkSelector.select(jwkSet);
    }

    @Bean
    public JwtDecoder jwtDecoder(RSAKey rsaKey) throws JOSEException{
        return NimbusJwtDecoder
        .withPublicKey(rsaKey.toRSAPublicKey())
        .build();
    }

    @Bean
    public JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwkSource){
        return new NimbusJwtEncoder(jwkSource);
    }
}
