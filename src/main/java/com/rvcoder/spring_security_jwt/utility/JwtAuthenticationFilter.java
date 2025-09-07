package com.rvcoder.spring_security_jwt.utility;

import com.rvcoder.spring_security_jwt.entity.UserDetailsEntity;
import com.rvcoder.spring_security_jwt.repository.UserDetailsRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger LOGGER = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    private final JWTService jwtUtil;
    private final UserDetailsRepository userDetailsRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String jwt = authorizationHeader.substring(7);  // Extract token part after "Bearer "
            try {
                String username = jwtUtil.extractEmail(jwt);  // Extract email from the JWT token
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UserDetailsEntity userDetails = userDetailsRepository.findByUserName(username);
                    LOGGER.debug("Error processing JWT: {}", userDetails);
                    if (jwtUtil.validateToken(jwt, userDetails)) {
                        UsernamePasswordAuthenticationToken authenticationToken =
                                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                        authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                    } else {
                        LOGGER.warn("JWT token is not valid");
                    }
                }
            } catch (Exception e) {
                LOGGER.error("Error processing JWT: {}", e.getMessage());
            }
        }

        filterChain.doFilter(request, response);
    }
}
