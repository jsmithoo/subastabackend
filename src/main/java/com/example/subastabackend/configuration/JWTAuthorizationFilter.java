package com.example.subastabackend.configuration;

import com.example.subastabackend.handler.ExceptionResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.*;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class JWTAuthorizationFilter extends OncePerRequestFilter {
    private static final String MSG_NOTFOUND_HEADER_AUTHORIZATION = "No se encontr\u00F3 header Authorization";
    private static final String MSG_UNAUTHORIZED = "No autorizado";
    private static final String MSG_INVALID_TOKEN = "El token no es v\u00E1lido";
    private static final String FIELD_ERROR = "error";
    private static final String MSG_ROLES_NOT_PRESENT = "No se pudo indentificar los roles";
    private static final String FIELD_SUBJECT = "subject";
    private static final String CHARACTER_ENCODING = "utf-8";
    private static final String PAYLOAD_USERNAME = "username";
    private static final String PAYLOAD_DISPLAY_NAME = "displayName";
    public static final String AUTO_OFFSET_RESET_CONFIG="latest";
    public static final String HEADER_AUTHORIZACION_KEY = "Authorization";
    public static final String TOKEN_BEARER_PREFIX = "Bearer ";
    // JWT
    public static final String ISSUER_INFO = "https://www.autentia.com/";
    public static final String DISPLAY_NAME = "displayName";
    public static final String USERNAME = "username";
    public static final long TOKEN_EXPIRATION_TIME = 864_000_000; // 10 day

    private final String secret = "123";
    public static final String PAYLOAD_ROLES="roles";

    private static final String[] AUTH_WHITELIST_FILTER = {
            "/v2/api-docs",
            "/configuration/ui",
            "/swagger-resources",
            "/configuration/security",
            "/swagger-ui.html",
            "/webjars",
            "/health",
            "/refresh",
            "/api/v1.0/auth/login",
            "/ws/**",
            "/ws/info",

    };
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {


        try {

            if (existsJWTToken(request)) {
                Claims claims = validateToken(request);
                if (claims.get(PAYLOAD_ROLES) != null) {
                    setUpSpringAuthentication(claims);
                } else {
                    PrintWriter writer = response.getWriter();
                    SecurityContextHolder.clearContext();
                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    response.setCharacterEncoding(CHARACTER_ENCODING);
                    ExceptionResponse errorResponse = new ExceptionResponse();
                    errorResponse.setErrorMessage(MSG_UNAUTHORIZED);
                    errorResponse.setUrl(request.getRequestURI());
                    writer.write(convertObjectToJson(errorResponse));
                    writer.flush();
                    writer.close();
                }
            } else {
                PrintWriter writer = response.getWriter();
                SecurityContextHolder.clearContext();
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.setCharacterEncoding(CHARACTER_ENCODING);
                ExceptionResponse errorResponse = new ExceptionResponse();
                errorResponse.setErrorMessage(MSG_UNAUTHORIZED);
                errorResponse.setUrl(request.getRequestURI());
                writer.write(convertObjectToJson(errorResponse));
                writer.flush();
                writer.close();
            }
            chain.doFilter(request, response);
        } catch (ExpiredJwtException | UnsupportedJwtException | MalformedJwtException | SignatureException | NullPointerException e) {
            PrintWriter writer = response.getWriter();
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setCharacterEncoding(CHARACTER_ENCODING);
            ExceptionResponse errorResponse = new ExceptionResponse();
            errorResponse.setErrorMessage(MSG_INVALID_TOKEN);
            errorResponse.setUrl(request.getRequestURI());
            writer.write(convertObjectToJson(errorResponse));
            writer.flush();
            writer.close();
        }
    }


    private Claims validateToken(HttpServletRequest request) {

        String jwtToken = request.getHeader(HEADER_AUTHORIZACION_KEY).replace(TOKEN_BEARER_PREFIX, "");
        return Jwts.parser()
                .setSigningKey(getSecret().getBytes())
                .parseClaimsJws(jwtToken)
                .getBody();
    }


    private void setUpSpringAuthentication(Claims claims) {
        @SuppressWarnings("unchecked")
        List<String> authorities = (List<String>) claims.get(PAYLOAD_ROLES);

        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(claims.getSubject(), null,
                authorities.stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role)).collect(Collectors.toList()));
        Object username = claims.get(PAYLOAD_USERNAME);
        if (username != null) {
            auth.setDetails(username);
        }
        SecurityContextHolder.getContext().setAuthentication(auth);

    }

    private boolean existsJWTToken(HttpServletRequest request) {
        String authenticationHeader = request.getHeader(HEADER_AUTHORIZACION_KEY);
        return authenticationHeader != null && authenticationHeader.startsWith(TOKEN_BEARER_PREFIX);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {

        return matcher(AUTH_WHITELIST_FILTER, request.getRequestURI());
    }

    private  String convertObjectToJson(Object object) throws JsonProcessingException {
        if (object == null) {
            return null;
        }
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(object);
    }

    private  boolean matcher(String[] whiteList,String url) {
        List<String> lista = Arrays.asList(whiteList);
        boolean match=false;
        int i=0;

        while(!match && i<lista.size() ) {

            if(url.contains(lista.get(i))) {
                match=true;
            }
            else {
                i++;
            }
        }


        return match;
    }



}
