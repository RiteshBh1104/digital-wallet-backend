package com.wallet.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.wallet.service.impl.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

    	System.out.println("Request URI = " + request.getRequestURI());
    	// Step 1 : Read Authorization Header
    	String authHeader = request.getHeader("Authorization");
    	System.out.println("Header = " + authHeader);
    	
    	// Step 2 : Validate Header
    	if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    	    filterChain.doFilter(request, response);
    	    return;
    	}

    	// Step 3 : Extract JWT Token
    	String jwt = authHeader.substring(7);
    	System.out.println("JWT = " + jwt);
    	
    	// Step 4 : Extract Username from JWT
    	String username = jwtService.extractUsername(jwt);
    	System.out.println("Username = " + username);
    	
    	// Step 5 : Check SecurityContext
    	if (username != null
    	        && SecurityContextHolder.getContext().getAuthentication() == null) {

    	    // Step 6 : Load Latest User Details from Database
    	    UserDetails userDetails =
    	            customUserDetailsService.loadUserByUsername(username);

    	    // Step 7 : Validate JWT Token
    	    if (jwtService.validateToken(jwt, userDetails)) {

    	        // Step 8 : Create Authentication Object
    	        UsernamePasswordAuthenticationToken authentication =
    	                new UsernamePasswordAuthenticationToken(
    	                        userDetails,
    	                        null,
    	                        userDetails.getAuthorities());

    	        // Step 9 : Store Authentication in SecurityContext
    	        SecurityContextHolder.getContext().setAuthentication(authentication);
    	        System.out.println("Authentication Stored");
    	    }
    	}

    	// Step 10 : Continue Filter Chain
    	filterChain.doFilter(request, response);
    	}
}
	/*
	 * Step 2
	 * JwtAuthenticationFilter
	 * extend OncePerRequestFilter 
	 * doFilterInternal() 
	 * Header check 
	 * Bearer check
	 * Username extraction 
	 * DB call 
	 * Token validation 
	 * Authentication object
	 * SecurityContextHolder 
	 * filterChain.doFilter()
	 */
	

