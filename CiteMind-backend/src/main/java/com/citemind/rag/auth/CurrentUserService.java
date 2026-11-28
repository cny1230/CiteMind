package com.citemind.rag.auth;

import com.citemind.rag.common.enums.SystemRole;
import com.citemind.rag.common.exception.ForbiddenException;
import com.citemind.rag.common.exception.UnauthorizedException;
import com.citemind.rag.common.security.AuthenticatedUser;
import com.citemind.rag.common.security.UserContext;
import org.springframework.stereotype.Service;

/**
 * 当前用户服务，通过 {@link UserContext} 获取当前请求用户。
 * <p>
 * 依赖 JwtAuthenticationFilter 在请求进入时设置 {@link UserContext}。
 */
@Service
public class CurrentUserService {

    /** 取当前用户：读 UserContext ThreadLocal 并转为业务层 CurrentUser；未认证返回 null（可选登录场景） */
    public CurrentUser get() {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：CurrentUserService.get");
    }

    /** 要求已登录：get() 为 null 抛 UnauthorizedException → 401；受保护 Service 的第一行调它 */
    public CurrentUser require() {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：CurrentUserService.require");
    }

    /** 要求管理员：require() 后校验 systemRole == ADMIN，否则抛 ForbiddenException → 403（管理员用户管理用） */
    public CurrentUser requireAdmin() {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：CurrentUserService.requireAdmin");
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // 【数据契约保留】以下嵌套 record/enum 是该模块对外的数据结构（接口契约的一部分），
    // 作为类型定义原样保留；其填充与消费逻辑已随业务实现一并剥离，待重新实现。
    // ─────────────────────────────────────────────────────────────────────────────

    public record CurrentUser(
            Long userId,
            String userCode,
            String displayName,
            SystemRole systemRole,
            boolean mustChangePassword
    ) {
        public CurrentUser(Long userId, String userCode, String displayName) {
            this(userId, userCode, displayName, SystemRole.USER, false);
        }
    }
}
