package com.example.subastabackend.service;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(String userName) {
        try{
            //-------------------------------------------------------------------------------
            //HEADER
            //-------------------------------------------------------------------------------
            //The JWT signature algorithm we will be using to sign the token
            SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.ES256;

            //Creating the Header of
            HashMap<String, Object> header = new HashMap<String,Object>();
            header.put("alg", signatureAlgorithm.toString()); //HS256
            header.put("typ","JWT");
            //-------------------------------------------------------------------------------
            //CREATING TOKEN + ADDING HEADER
            //-------------------------------------------------------------------------------
            //Generate tokenJWT + adding header
            JwtBuilder tokenJWT = Jwts
                    .builder()
                    .setHeader(header)
                    .claim("username", userName)
                    .claim("roles", List.of("ROLE_ADMIN","ROLE_GUEST"))
                    .setIssuedAt(new Date())
                    .signWith(SignatureAlgorithm.HS256, secret.getBytes(StandardCharsets.UTF_8))
                    .setExpiration(Date.from(Instant.now().plus(1,ChronoUnit.HOURS)));

            //-------------------------------------------------------------------------------
            //CREATING TOKEN + ADDING HEADER
            //-------------------------------------------------------------------------------
            //Compact the tokenJWT + save the value in tokenJWTString
            String tokenJWTString = tokenJWT.compact();
            System.out.println(tokenJWTString);
            //Response to Request from Controller
            return tokenJWTString;
        }catch (Exception e) {
            System.out.println(e);
            return "Error creating the token JWT" + e;
        }
    }
}

