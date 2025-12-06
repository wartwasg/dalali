package com.fintech.dalali.security;


import com.fintech.dalali.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtUtil {
  @Value("${jwt.secret}")
    String security_key;
  @Value("${jwt.expirationMs}")
    Long expirationMs;
  public Key getKey(){
        byte[] keyBytes = Base64.getDecoder().decode(security_key);
        return Keys.hmacShaKeyFor(keyBytes);
    }
    public String generateToken(User user){
      return Jwts.builder()
              .subject(user.getEmail())
              .issuedAt(new Date())
              .expiration(new Date(expirationMs+System.currentTimeMillis()))
              .signWith(getKey())
              .compact();
    }
    public String extraEmail(String token){
        return Jwts.parser()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
    public boolean validateToken(String token){
      return Jwts.parser()
              .setSigningKey(getKey())
              .build()
              .parseClaimsJws(token)
              .getBody()
              .getExpiration()
              .before(new Date());
    }
}
