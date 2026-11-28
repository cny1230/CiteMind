package com.citemind.rag.auth.security;

import com.citemind.rag.auth.config.AuthProperties;
import com.citemind.rag.common.enums.SystemRole;
import com.citemind.rag.common.exception.UnauthorizedException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

/**
 * JWT Access Token 签发与解析服务。
 * <p>
 * 使用 HMAC-SHA 签名，密钥从配置读取，最短要求 32 字节。
 */
@Service
public class JwtAccessTokenService {

    /** HMAC 签名密钥：构造时从 AuthProperties 派生一次并缓存，全类复用 */
    private final SecretKey secretKey;

    /** 时间源：iat/exp 都从这里取 */
    private final Clock clock;

    /** 认证配置：issuer、access 有效期（分钟） */
    private final AuthProperties properties;

    /**
     * 构造时完成密钥派生（装配代码，非业务逻辑）：
     * HS256 要求密钥 ≥32 字节，配置过短会在 hmacShaKeyFor 抛 WeakKeyException——配置错误当场暴露。
     */
    public JwtAccessTokenService(AuthProperties properties, Clock clock) {
        this.properties = properties;
        this.clock = clock;
        this.secretKey = Keys.hmacShaKeyFor(properties.getJwtSecret().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 签发 Access Token（JJWT 0.12 API，与 0.11 旧教程 API 不同）：
     * sub=userId，claims 带 userCode/displayName/systemRole/mustChangePassword，
     * iss=配置 issuer，iat=clock.instant()，exp=iat+accessTokenExpireMinutes，
     * signWith(secretKey)（32 字节自动选 HS256），compact() 返回字符串。
     */
    public String issue(TokenSubject subject) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：JwtAccessTokenService.issue");
    }

    /**
     * 解析校验 Access Token 还原为 AccessTokenClaims（Jwts.parser().verifyWith(key).build()
     * .parseSignedClaims(token).getPayload()）。
     * 签名错/过期（JwtException 子类）→ 抛 UnauthorizedException（协议级失败 → 401 → 前端静默刷新），
     * 不要包成 BusinessException；systemRole 用 SystemRole.valueOf 还原。
     */
    public AccessTokenClaims parse(String token) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：JwtAccessTokenService.parse");
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // 【数据契约保留】以下嵌套 record/enum 是该模块对外的数据结构（接口契约的一部分），
    // 作为类型定义原样保留；其填充与消费逻辑已随业务实现一并剥离，待重新实现。
    // ─────────────────────────────────────────────────────────────────────────────

    public record TokenSubject(
            Long userId,
            String userCode,
            String displayName,
            SystemRole systemRole,
            boolean mustChangePassword
    ) {
    }

    public record AccessTokenClaims(
            Long userId,
            String userCode,
            String displayName,
            SystemRole systemRole,
            boolean mustChangePassword,
            Instant issuedAt,
            Instant expiresAt
    ) {
    }
}
