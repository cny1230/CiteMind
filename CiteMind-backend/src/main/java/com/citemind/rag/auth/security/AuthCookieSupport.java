package com.citemind.rag.auth.security;

import com.citemind.rag.auth.config.AuthProperties;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;

/**
 * Refresh Token Cookie 读写工具。
 * <p>
 * Refresh token 存储为 httpOnly、Secure（生产）、SameSite=Lax 的 Cookie。
 */
@Component
@RequiredArgsConstructor
public class AuthCookieSupport {

    /** 依赖：cookie 名 / secure 开关 / 有效期全部来自 AuthProperties */
    private final AuthProperties properties;

    /**
     * 写 Refresh Cookie（docs/02 §1.1 的 Set-Cookie 契约）：
     * httpOnly(true) → JS 读不到，XSS 偷不走；secure(properties.isRefreshCookieSecure()) → 生产只走 HTTPS；
     * sameSite("Lax") → 跨站请求基本不携带，CSRF 防线；path("/api/auth") → 只有认证接口携带，暴露面最小；
     * maxAge(Duration.ofDays(refreshTokenExpireDays)) → 与 14 天有效期对齐。
     * 用 ResponseCookie 构建，response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString()) 写回。
     */
    public void write(HttpServletResponse response, String refreshToken) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：AuthCookieSupport.write");
    }

    /** 读 Refresh Token：遍历 request.getCookies()（可能为 null，要判空）按名匹配，找不到返回 Optional.empty() */
    public Optional<String> read(HttpServletRequest request) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：AuthCookieSupport.read");
    }

    /**
     * 清 Cookie：同名 + path 等属性与写入时完全一致 + maxAge(Duration.ZERO)，浏览器立即删除。
     * ⚠️ 属性不一致浏览器认不出是同一个 Cookie，会清不掉。
     */
    public void clear(HttpServletResponse response) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：AuthCookieSupport.clear");
    }
}
