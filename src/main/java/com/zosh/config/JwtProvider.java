package com.zosh.config;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.security.core.Authentication;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtProvider {

    private static final SecretKey key = Keys.hmacShaKeyFor(jwtConstant.SECRET_KEY.getBytes());

    public static String generateToken(Authentication auth) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

        // Token valid for 24 hours
        long expMillis = nowMillis + 1000 * 60 * 60 * 24;
        Date exp = new Date(expMillis);

        return Jwts.builder()
                .setIssuer("CodewithAbhishek")
                .setIssuedAt(now)
                .setExpiration(exp)
                .claim("email", auth.getName())
                .signWith(key)
                .compact();
    }

    public static String getEmailFromJwtToken(String jwt) {
        jwt = jwt.substring(7); // Remove "Bearer " prefix

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        return String.valueOf(claims.get("email"));
    }
}
