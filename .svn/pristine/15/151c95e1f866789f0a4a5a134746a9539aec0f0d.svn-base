package com.credentek.fantailp.config;
import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.credentek.fantailp.service.JwtUserDetailsService;


import io.jsonwebtoken.Claims;

//import com.javainuse.service.JwtUserDetailsService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
@Component
public class JwtFilter extends OncePerRequestFilter {

	private static final Logger logger = LogManager.getLogger(JwtFilter.class);
	@Autowired
	private TokenManager tokenManager;
	String userName = "";
	String password = "";
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		logger.info("inside JwtFilter doFilterInternal()");
		String tokenHeader = request.getHeader("Authorization");
		String token = null;

		if (tokenHeader != null && tokenHeader.startsWith("Bearer ") ) {
			token = tokenHeader.substring(7);
			if(tokenManager.validateJwtToken(token)) {
				Claims claims = Jwts.parser().setSigningKey("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}").parseClaimsJws(token).getBody();
				userName = claims.get("UserName").toString();
				try {
					UserDetails userDetails = loadUserByUsername();
					UsernamePasswordAuthenticationToken
					authenticationToken = new UsernamePasswordAuthenticationToken(
							userDetails, null,
							userDetails.getAuthorities());
					authenticationToken.setDetails(new
							WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authenticationToken);
				} catch (IllegalArgumentException e) {
					logger.error("Unable to get JWT Token", e);
					response.setStatus(401, "Session Time Out");
				} catch (ExpiredJwtException e) {
					logger.error("JWT Token has expired", e);
					response.setStatus(401, "Session Time Out");
				}	
			} else {
				tokenManager.invalidateJwtToken(token, userName);
				response.setStatus(401, "Session Time Out");
			}

		} 
		filterChain.doFilter(request, response);
	}

	public UserDetails loadUserByUsername(){
		return new User(userName, "", 
				new ArrayList<>()); 
	} 
}
