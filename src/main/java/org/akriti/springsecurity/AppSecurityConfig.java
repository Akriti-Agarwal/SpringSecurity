package org.akriti.springsecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.annotation.PersistenceExceptionTranslationPostProcessor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.SecurityBuilder;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.ArrayList;
import java.util.List;

//@Configuration
//@EnableWebSecurity
//public class AppSecurityConfig
//{
//    @Autowired
//    private UserDetailsService userDetailsService;
//    @Bean
//    public AuthenticationProvider authenticationProvider()
//    {
//        DaoAuthenticationProvider Provider = new DaoAuthenticationProvider(userDetailsService);
//
//        Provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
//        return Provider;
//    }
//
//
//}
//
//@Configuration
//@EnableWebSecurity
//public class AppSecurityConfig implements WebSecurityConfigureAdapter {
//    @Override
//    public void configure(SecurityBuilder builder) {
//
//    }
//
//    @Override
//    public void init(SecurityBuilder builder) {
//
//    }
//
//    @Autowired
//    private UserDetailsService userDetailsService;
////    @Autowired
////    private HandlerExceptionResolver handlerExceptionResolver;
////    @Autowired
////    private PersistenceExceptionTranslationPostProcessor persistenceExceptionTranslationPostProcessor;
//
//    //    @Bean
//
//
//    @Override
//    public void configure(HttpSecurity http) throws Exception
//    {
//        http
//
//    .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(authorizeRequests -> authorizeRequests.anyRequest().authenticated())
//            .formLogin(form -> form
//                    .loginPage("/login")
//                    .loginProcessingUrl("/login")
//                    .usernameParameter("username")
//                    .passwordParameter("password")
//                    .defaultSuccessUrl("/home", true)
//                    .failureUrl("/login?error=true")
//                    .permitAll()
//            )
//            .logout(logout -> logout
//                    .logoutUrl("/logout")
//                    .invalidateHttpSession(true)
//                    .clearAuthentication(true)
//                    .deleteCookies("JSESSIONID")
//                    .logoutSuccessUrl("/logout-success")
//                    .permitAll()
//            );
//
//    }
//}
//
//
@Configuration
@EnableWebSecurity
public class AppSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login").permitAll()   // ✅ VERY IMPORTANT
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")                     // custom page
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/home", true)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/logout-success")
                        .permitAll()
                );

        return http.build();
    }


    ////    public AuthenticationProvider authenticationProvider() {
    ////        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    ////        provider.setUserDetailsService(userDetailsService);
    ////        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
            @Bean
            public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService) {
                DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
                provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); // works for testing only
               // provider.setPasswordEncoder(new BCryptPasswordEncoder());
                return provider;
            }
}
