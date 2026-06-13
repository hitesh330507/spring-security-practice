package com.Ninja.Spring_Security.Securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@SuppressWarnings("deprecation")
@Configuration
@EnableWebSecurity
public class securityconfig {


    @Autowired
    private UserDetailsService User;
    @Bean
    public AuthenticationProvider authenicator (){
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
        provider.setUserDetailsService(User);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(15));
        return provider;
    }


    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        http.csrf(customizer -> customizer.disable());
        http.authorizeHttpRequests(request -> request.anyRequest().authenticated());
        http.httpBasic(Customizer.withDefaults());
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.authenticationProvider(authenicator());
        return http.build();
    }

    public AuthenticationManager authenticationManager(){
        return authenticationManager();
    }


}


    
//     @Bean
//     @SuppressWarnings("deprecation") // Suppress deprecation warning for educational purposes
//     public UserDetailsService userDetailsService() {
        
//         // Using withDefaultPasswordEncoder() - DEPRECATED METHOD
//         UserDetails user = User
//                 .withDefaultPasswordEncoder()  // This is deprecated!
//                 .username("Ninja")             // Fixed: was "Username"
//                 .password("Ninja@123")
//                 .roles("USER")                 // This sets ROLE_USER
//                 .build();
        
//         // You can also create multiple users
//         UserDetails admin = User
//                 .withDefaultPasswordEncoder()
//                 .username("admin")
//                 .password("admin123")
//                 .roles("ADMIN", "USER")        // Multiple roles
//                 .build();
        
//         // Don't forget to pass the users to the manager!
//         return new InMemoryUserDetailsManager(user, admin);
//     }
// }

/*
 * IMPORTANT NOTES ABOUT withDefaultPasswordEncoder():
 * 
 * 1. It's DEPRECATED since Spring Security 5.0
 * 2. It uses DelegatingPasswordEncoder with a default encoding of bcrypt
 * 3. The password will be prefixed with {noop} or {bcrypt} etc.
 * 4. It's meant ONLY for demos and getting started quickly
 * 5. DO NOT use in production - use proper PasswordEncoder beans instead
 * 
 * What it actually does:
 * - Creates a DelegatingPasswordEncoder
 * - Uses bcrypt as default encoder
 * - Adds the encoding prefix to your password
 * 
 * Why it's deprecated:
 * - Couples password encoding with user creation
 * - Makes it harder to configure different encoders
 * - Not flexible for production needs
 * - Spring wants you to use explicit PasswordEncoder beans
 */