package com.credentek.fantailp.config;

import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.HeaderWriter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@EnableWebSecurity
public class DefaultWebSecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private JwtAuthenticationEntryPoint authenticationEntryPoint;
	@Autowired
	private UserDetailsService userDetailsService;
	@Autowired
	private JwtFilter filter;
	
	
	private final HostFilter hostfilter = new HostFilter();
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
//	      return  NoOpPasswordEncoder.getInstance();
	}

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
	}

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

	@Bean
	public CorsFilter corsFilter() {
		CorsConfiguration corsConfig = new CorsConfiguration();
		corsConfig.addAllowedOrigin("*");
		corsConfig.addAllowedMethod("*");
		corsConfig.addAllowedHeader("*");

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", corsConfig);

		return new CorsFilter(source);
	}

	

	 
	
	
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
//        http
//                .cors().and()
//                .csrf().disable()
//                .authorizeRequests()
//                .antMatchers("/rest/*").authenticated().and()
//                .httpBasic().and()
//                .headers().frameOptions().disable()
//                //Rememberme configuration
//                .and()
//                .rememberMe()
//                .rememberMeCookieDomain("domain")
//                .tokenValiditySeconds(900)
//                .useSecureCookie(true)
//                //login configuration
//                /*.and()
//                .formLogin().defaultSuccessUrl("/login/index")
//                .loginPage("/login")
//                .failureUrl("/login")*/
//                //logout configuration
//                .and()
//                .logout().deleteCookies("dummy")
//                .logoutSuccessUrl("/login")
//                //sessionManagement
//                .and()
//                .sessionManagement().invalidSessionUrl("/")
//                .maximumSessions(1).maxSessionsPreventsLogin(false);

//		http.csrf().disable().cors().and().authorizeRequests().antMatchers("/login").permitAll()
//				.antMatchers("/shwoLogin").permitAll().antMatchers("/captcha").permitAll()
//				.antMatchers("/ValidateHashKey").permitAll().antMatchers("/generateThirdPartyToken")
//				.permitAll().antMatchers("/validate2FAOtp").permitAll().antMatchers("/sendOtp").permitAll()
//				.antMatchers("/validateOtp").permitAll().antMatchers("/setPassword").permitAll().antMatchers("/changePassword").permitAll()
//				.anyRequest().authenticated().and().exceptionHandling()
//				.authenticationEntryPoint(authenticationEntryPoint).and().sessionManagement()
//				.sessionCreationPolicy(SessionCreationPolicy.STATELESS).and().headers().addHeaderWriter((request, response) -> response.setHeader("Host", "yesBank.com")); // Add Host header;
//		        http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
//		        
//		        http.headers().addHeaderWriter(new StaticHeadersWriter("X-XSS-Protection", "0; mode=block"));

		http.csrf().disable()
        .cors().and()
        .authorizeRequests()
            .antMatchers("/login").permitAll()
            .antMatchers("/shwoLogin").permitAll()
            .antMatchers("/captcha").permitAll()
            .antMatchers("/ValidateHashKey").permitAll()
            .antMatchers("/generateThirdPartyToken").permitAll()
            .antMatchers("/validate2FAOtp").permitAll()
            .antMatchers("/sendOtp").permitAll()
            .antMatchers("/validateOtp").permitAll()
            .antMatchers("/setPassword").permitAll()
            .antMatchers("/changePassword").permitAll()
            .anyRequest().authenticated()
        .and()
        .exceptionHandling().authenticationEntryPoint(authenticationEntryPoint)
        .and()
        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        .and()
        .headers().addHeaderWriter((request, response) -> {
            response.setHeader("X-XSS-Protection", "0; mode=block");
            response.setHeader("Content-Security-Policy", "default-src 'self'; form-action 'self'; object-src 'none'; frame-ancestors 'none'; upgrade-insecure-requests; block-all-mixed-content");
            response.setHeader("Referrer-Policy", "no-referrer");
            response.setHeader("X-Permitted-Cross-Domain-Policies", "None");
            response.setHeader("Cross-Origin-Embedder-Policy", "require-corp");
            response.setHeader("Cross-Origin-Opener-Policy", "same-origin");
            response.setHeader("Cross-Origin-Resource-Policy", "same-origin");
            response.setHeader("Permissions-Policy", "accelerometer=0, ambient-light-sensor=(), autoplay=(), battery=O, camera=O, cross-origin-isolated=(), display-capture=(), document-domain=(), encrypted-media=0, execution-while-not-rendered=(), execution-while-out-of-viewport=(), fullscreen=(), geolocation=O, gyroscope=(), keyboard-map=), magnetometer=O, microphone=(), midi=(), navigation-override=0, payment=0, picture-in-picture=(), publickey-credentials-get=0, screen-wake-lock=(), sync-xhr=O, usb=0, web-share=), xr-spatial-tracking=0");
            response.setHeader("Clear-Site-Data", "\"cache\",\"cookies\",\"storage\"");
            response.setHeader("X-Frame-Options", "DENY");
        });
		 http.addFilterBefore(hostfilter, UsernamePasswordAuthenticationFilter.class)
         .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

	}

	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		CorsConfiguration corsConfiguration = new CorsConfiguration();
		corsConfiguration.setAllowedOrigins(Arrays.asList("*"));
		corsConfiguration.setAllowCredentials(false);
		corsConfiguration.setAllowedMethods(Arrays.asList("*"));
		corsConfiguration.applyPermitDefaultValues();
		source.registerCorsConfiguration("/**", corsConfiguration);
		return source;
	}
	
}
