package com.example.SpringSecurity.config.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.SpringSecurity.service.security.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

// TODO: Auto-generated Javadoc
/**
 * The Class JwtAuthenticationFilter.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	/** The jwt service. */
	@Autowired
	private JwtService jwtService;
	
	/** The user detail service. */
	@Autowired
	private UserDetailsService userDetailService;
	

	/**
	 * Do filter internal.
	 * este metodo se ejecuta al principio de cada ejecucion para la utenticación
	 *
	 * @param request the request
	 * @param response the response
	 * @param filterChain the filter chain
	 * @throws ServletException the servlet exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	 @Override
	    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	            throws ServletException, IOException {
	       
	        final String token = getTokenFromRequest(request);
	        final String username;

	        //si en la peticion nollega el token pues no hace nada y sale del metodo con el return
	        if (token==null)
	        {
	            filterChain.doFilter(request, response);
	            return;
	        }

	        username=jwtService.getUsernameFromToken(token);

	        if (username!=null && SecurityContextHolder.getContext().getAuthentication()==null)
	        {
	            UserDetails userDetails=userDetailService.loadUserByUsername(username);

	            if (jwtService.isTokenValid(token, userDetails))
	            {
	                UsernamePasswordAuthenticationToken authToken= new UsernamePasswordAuthenticationToken(
	                    userDetails,
	                    null,
	                    userDetails.getAuthorities());

	                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

	                SecurityContextHolder.getContext().setAuthentication(authToken);
	            }

	        }
	        
	        filterChain.doFilter(request, response);
	    }
	
    /**
     * Gets the token from request.
     *
     * @param request the request
     * @return the token from request
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        final String authHeader=request.getHeader(HttpHeaders.AUTHORIZATION);

        if(StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer "))
        {
            return authHeader.substring(7);
        }
        return null;
    }

}
