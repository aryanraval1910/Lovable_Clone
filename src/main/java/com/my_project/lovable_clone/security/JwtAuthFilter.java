package com.my_project.lovable_clone.security;

import com.my_project.lovable_clone.dto.auth.JwtUserPrincipal;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private final AuthUtil authUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("incoming request: {}", request.getRequestURI());

        final String requestHeaderToken = request.getHeader("Authorization");
        if(requestHeaderToken == null || !requestHeaderToken.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Authorization: Bearer dfsdfasdd.sdfwgasfsdfaSD.asdfq3ewfsdf4r
        String jwtToken = requestHeaderToken.split("Bearer ")[1];

        JwtUserPrincipal user = authUtil.verifyAccessToken(jwtToken);

        if(user != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // here we aren't making any database call reason being SecurityContextHolder should hold most required information about the user i.e userId, username, and authorities
            // that is something we can get from jwt token only

            //pros:
            // no need to make databse call

            // cons:
            // what if server changes the user role then we are still having older token so it might possible that user unable to access the resource that it should be after the role updation
            // what if server has deactivated the user still older token until it expires, user has access to the system
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(user, null, user.authorities());

            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }

        filterChain.doFilter(request, response);

    }
}
