package com.citemind.rag.auth.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.citemind.rag.auth.config.AuthProperties;
import com.citemind.rag.auth.mapper.UserRefreshTokenMapper;
import com.citemind.rag.auth.model.entity.UserRefreshToken;
import com.citemind.rag.auth.service.PasswordHasher;
import com.citemind.rag.auth.service.RefreshTokenRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

/**
 * Refresh Token 管理服务。
 * <p>
 * Refresh token 格式为 {@code tokenId.secret}，tokenId 明文字段索引查找记录，
 * secret 部分 bcrypt 哈希存储。签发和吊销均操作 user_refresh_tokens 表。
 */
@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    /** 安全随机源：生成 secret 的 32 字节熵源（带初始化的 final 字段不进 @RequiredArgsConstructor 构造器） */
    private final SecureRandom secureRandom = new SecureRandom();

    /** ① 的时间源：过期时间、吊销时间、isActive 判断的"现在"都从这里取 */
    private final Clock clock;

    /** ① 的哈希器：secret 的 BCrypt 哈希与校验复用同一实现 */
    private final PasswordHasher passwordHasher;

    /** 认证配置：refresh token 有效期（天） */
    private final AuthProperties properties;

    /** user_refresh_tokens 表访问：insert、按 tokenId 查、原子吊销 */
    private final UserRefreshTokenMapper userRefreshTokenMapper;

    /** secret 字节长度：32 字节熵 → Base64URL 43 字符，熵充足且远小于 BCrypt 72 字节上限 */
    private static final int SECRET_BYTES = 32;

    /**
     * 签发 Refresh Token：
     * tokenId = UUID 去横线（明文入库走索引）；secret = secureRandom 32 字节 → Base64 URL 无填充；
     * tokenHash = passwordHasher.hash(secret)；expiresAt = LocalDateTime.now(clock) + refreshTokenExpireDays；
     * 组装实体（revokedAt 置 null）insert，然后把实体转成 RefreshTokenRecord。
     * ⚠️ 明文 token 只在这一刻存在（即将进 Cookie），落库的只有哈希。
     * 返回 IssuedRefreshToken(明文token, record)。
     */
    public IssuedRefreshToken issue(Long userId) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：RefreshTokenService.issue");
    }

    /**
     * 验证 Refresh Token：
     * 按第一个 "." 拆 tokenId/secret（Base64URL 字母表不含 "."，拆分安全；拆不出两段即非法）→
     * selectOne(LambdaQueryWrapper eq tokenId) 走索引定位唯一行——BCrypt 约 100ms/次，严禁全表逐行验证 →
     * passwordHasher.matches(secret, tokenHash)，false 即伪造 → 401 →
     * record.isActive(LocalDateTime.now(clock)) 为 false（已吊销/已过期）→ 401。
     * 所有失败一律抛同一句 UnauthorizedException，不泄露具体原因。
     */
    public RefreshTokenRecord resolve(String refreshToken) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：RefreshTokenService.resolve");
    }

    /**
     * 原子吊销：调 userRefreshTokenMapper.revokeByIdIfActive(record.id(), LocalDateTime.now(clock))，
     * SQL 带 "and revoked_at is null"，只吊销仍有效的记录。
     * 返回受影响行数：0 = 已被并发请求抢先吊销（即重放），由调用方处置（R1.4 竞态约束）。
     */
    public int revokeActive(RefreshTokenRecord record) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：RefreshTokenService.revokeActive");
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // 【数据契约保留】以下嵌套 record/enum 是该模块对外的数据结构（接口契约的一部分），
    // 作为类型定义原样保留；其填充与消费逻辑已随业务实现一并剥离，待重新实现。
    // ─────────────────────────────────────────────────────────────────────────────

    public record IssuedRefreshToken(String refreshToken, RefreshTokenRecord record) {
    }
}
