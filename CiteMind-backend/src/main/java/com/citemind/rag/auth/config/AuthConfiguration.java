package com.citemind.rag.auth.config;

import com.citemind.rag.auth.service.PasswordHasher;
import com.citemind.rag.common.exception.BusinessException;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.time.Clock;

/**
 * 认证模块配置，注册 PasswordHasher 和 Clock Bean。
 */
@Configuration
@EnableConfigurationProperties(AuthProperties.class)
public class AuthConfiguration {

    /** BCrypt 只处理输入的前 72 字节，超出部分被静默截断——所有入口按此上限防御 */
    private static final int BCRYPT_MAX_INPUT_BYTES = 72;

    /** 全局统一时间源：所有"当前时间"从注入的 Clock 取，测试时可换成固定时钟 */
    @Bean
    Clock authClock() {
        return Clock.systemDefaultZone();
    }

    /** PasswordHasher 默认实现：实现在第三方 jar 里贴不了 @Component，只能 @Bean + 匿名类装配 */
    @Bean
    PasswordHasher defaultPasswordHasher() {
        /** BCrypt 编码器实例，被下方匿名类捕获复用（encode/matches 共用同一套强度配置） */
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return new PasswordHasher() {
            /** 哈希入口：先做 72 字节防御，再生成自带盐值的 BCrypt 哈希 */
            @Override
            public String hash(String rawPassword) {
                validateInputLength(rawPassword);
                return encoder.encode(rawPassword);
            }
            /** 校验入口：同样的防御后再比对，保证哈希与校验口径一致 */
            @Override
            public boolean matches(String rawPassword, String passwordHash) {
                validateInputLength(rawPassword);
                return encoder.matches(rawPassword, passwordHash);
            }
            /** 长度防御：null 或超 72 字节（按 UTF-8 字节算，非字符数）直接拒绝，杜绝静默截断 */
            private void validateInputLength(String rawValue) {
                if (rawValue == null || rawValue.getBytes(StandardCharsets.UTF_8).length > BCRYPT_MAX_INPUT_BYTES) {
                    throw new BusinessException("密码长度超过安全上限，请控制在 72 字节以内");
                }
            }
        };
    }
}
