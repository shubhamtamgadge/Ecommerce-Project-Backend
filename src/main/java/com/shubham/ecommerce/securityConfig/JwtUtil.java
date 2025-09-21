package com.shubham.ecommerce.securityConfig;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET_KEY_STRING ="$hubhaMuiefheygu4hucighm097mt43jf980mt4938tjuuejnfini";

    private final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());

    public String generateToken(String email){
        String token = Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*3000))
                .signWith(SECRET_KEY).compact();

        return token;
    }

    //Token Validation

    public  Boolean validateToken(String token){
        try {
            Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);

            return true;
        }
        catch (ExpiredJwtException | SignatureException e){
            System.out.println("error in validation" + e.getMessage());
            return false;
        }
        catch( Exception e){
            System.out.println("error in validation" + e.getMessage());
            return false;
        }
    }

}
