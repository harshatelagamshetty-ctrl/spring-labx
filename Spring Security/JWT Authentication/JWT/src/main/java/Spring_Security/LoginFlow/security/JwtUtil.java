package Spring_Security.LoginFlow.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    String secretKey;

    public String generateToken(String username){
        return Jwts.builder()
                .signWith(getSecretKey())
                .subject(username)
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .issuedAt(new Date())
                .compact();
    }

    public Claims extractClaims(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token).getPayload();
    }

    public String getUsername(String token){
        return extractClaims(token).getSubject();
    }

    public SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }
}
