package com.citemind.rag.auth.service;

import com.citemind.rag.common.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

/**
 * 密码策略校验：最小长度、字母+数字组合、BCrypt 字节上限。
 * <p>
 * 供 {@link AuthService} 注册和 {@link AccountService} 修改密码共用。
 */
@Component
public class PasswordPolicyValidator {

    /** 密码最小长度（R1.7"长度"维度，项目未硬性规定，定为 8） */
    private static final int MIN_PASSWORD_LENGTH = 8;

    /** 密码最大字节数（同 BCrypt 的 72 字节上限） */
    private static final int MAX_PASSWORD_BYTES = 72;

    /**
     * 校验明文密码策略，不满足抛 BusinessException（消息直接给用户）：
     * 长度 ≥ 8 → 必须同时含字母和数字（R1.7 复杂度）→ UTF-8 字节数 ≤ 72
     * （用 getBytes(UTF_8).length：一个中文 = 1 字符但 3 字节）。
     * 供 AuthService.register 与 AccountService.changePassword 共用。
     */
    public void validate(String rawPassword) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：PasswordPolicyValidator.validate");
    }
}
