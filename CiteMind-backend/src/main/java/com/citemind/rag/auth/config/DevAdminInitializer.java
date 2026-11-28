package com.citemind.rag.auth.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.citemind.rag.auth.service.PasswordHasher;
import com.citemind.rag.common.enums.SystemRole;
import com.citemind.rag.common.enums.UserStatus;
import com.citemind.rag.user.mapper.UserMapper;
import com.citemind.rag.user.model.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * 仅在 dev 环境确保一个可预测的管理员账号存在，避免本地调试还要额外手工开户。
 * <p>
 * 通过 {@code citemind.rag.dev-admin.*} 配置项自定义账号信息。
 */
@Slf4j
@Component
@Profile("dev")
@RequiredArgsConstructor
public class DevAdminInitializer implements ApplicationRunner {

    /** dev 管理员登录名（application-dev.yml 的 citemind.rag.dev-admin.username） */
    @Value("${citemind.rag.dev-admin.username}")
    private String username;

    /** dev 管理员邮箱 */
    @Value("${citemind.rag.dev-admin.email}")
    private String email;

    /** dev 管理员显示名 */
    @Value("${citemind.rag.dev-admin.display-name}")
    private String displayName;

    /** dev 管理员明文初始密码（仅 dev，哈希后落库） */
    @Value("${citemind.rag.dev-admin.password}")
    private String password;

    /** dev 管理员展示码 */
    @Value("${citemind.rag.dev-admin.user-code}")
    private String userCode;

    /** users 表访问：查重与插入 */
    private final UserMapper userMapper;

    /** ① 的哈希器：管理员密码同样走 BCrypt */
    private final PasswordHasher passwordHasher;

    /**
     * 启动完成后执行一次：确保 dev 有可预测的管理员账号（幂等——已存在则跳过，不覆盖改过的密码）。
     * 不存在则组装 User：ADMIN / ACTIVE / mustChangePassword=false，密码 passwordHasher.hash 后落库，
     * userCode 用配置值，最后 log.info 提示创建结果。
     * ⚠️ @Profile("dev") 是安全边界：可预测密码的账号绝不能进生产，别改成无条件执行。
     */
    @Override
    public void run(ApplicationArguments args) {
        // TODO(你)：按上方注释实现
        throw new UnsupportedOperationException("待实现：DevAdminInitializer.run");
    }
}
