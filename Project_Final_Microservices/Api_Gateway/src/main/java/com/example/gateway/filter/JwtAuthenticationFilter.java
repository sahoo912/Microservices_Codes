package com.example.gateway.filter;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.gateway.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


/**
 * JWT filter for Gateway.
 * Validates token and sets authentication for routing requests.
 */

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtService jwtService;

/**
     * Skips filtering for public and Swagger endpoints.
     */

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
	    String path = request.getRequestURI();

	    return path.startsWith("/h2-console")
	        || path.startsWith("/swagger-ui")
	        || path.startsWith("/v3/api-docs")
	        || path.contains("/v3/api-docs")   // ✅ already present
	        || path.contains("/swagger-ui")
	        || path.startsWith("/auth")

	        || path.equals("/v3/api-docs")   // ✅ FINAL CRITICAL FIX

	        
	        // ✅ ✅ ADD THIS LINE (CRITICAL FIX)
	        || path.contains("/auth/v3/api-docs");   // ✅ NEW
	    
	    
	}

/**
     * Extracts JWT, validates it, and sets authentication in security context.
     */


	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authHeader = request.getHeader("Authorization");

		System.out.println("URI = " + request.getRequestURI());
		System.out.println("AUTH HEADER = " + authHeader);

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		String jwt = authHeader.substring(7);
		System.out.println("RAW TOKEN = " + jwt);

		String username = null;
		String role = null;

		try {
			username = jwtService.extractUsername(jwt);
			role = jwtService.extractRole(jwt);

			System.out.println("USERNAME = " + username);
			System.out.println("RAW ROLE FROM TOKEN = " + role);

		} catch (Exception e) {
			System.out.println("JWT PARSING FAILED ❌");
			e.printStackTrace();
		}

		// Clean and normalize the extracted role string
		if (role != null) {
			role = role.replace("[", "").replace("]", "").trim();

			if (role.startsWith("ROLE_")) {
				role = role.substring(5);
			}
		}


		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

		    String cleanRoleForContext = "ROLE_" + role;

		    UsernamePasswordAuthenticationToken authToken =
		            new UsernamePasswordAuthenticationToken(
		                    username,
		                    null,
		                    List.of(new SimpleGrantedAuthority(cleanRoleForContext))
		            );

		    SecurityContextHolder.getContext().setAuthentication(authToken);
		}
		// Fallback for cases where username is null or already authenticated
		filterChain.doFilter(request, response);

		
		
	}
}