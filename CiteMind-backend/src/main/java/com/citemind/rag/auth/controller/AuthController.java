package com.citemind.rag.auth.controller;

import com.citemind.rag.auth.CurrentUserService;
import com.citemind.rag.auth.model.dto.LoginRequest;
import com.citemind.rag.auth.model.dto.RegisterRequest;
import com.citemind.rag.auth.model.vo.AuthTokensResponse;
import com.citemind.rag.auth.model.vo.CurrentUserProfileResponse;
import com.citemind.rag.auth.security.AuthCookieSupport;
import com.citemind.rag.auth.service.AuthService;
import com.citemind.rag.auth.service.AuthService.AuthTokens;
import com.citemind.rag.common.api.ApiResponse;
import com.citemind.rag.common.exception.UnauthorizedException;
import com.citemind.rag.common.log.OperationLog;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证控制器，提供登录、注册、刷新令牌、登出、获取当前用户等接口。
 * <p>
 * 刷新令牌通过 httpOnly Cookie 下发，前端无需手动处理。
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    /** 认证流程编排（⑧）：login/register/refresh/logout 的业务都在它里面 */
    private final AuthService authService;

    /** Refresh Cookie 读写（⑤）：write/read/clear 三个方法覆盖 Cookie 生命周期 */
    private final AuthCookieSupport authCookieSupport;

    /** 当前用户门面（⑦）：/me 用 require() 取登录身份 */
    private final CurrentUserService currentUserService;

    /**
     * 登录：access 进响应体（AuthTokensResponse），refresh 写 httpOnly Cookie（不进响应体）。
     * 为什么 service 返回 AuthTokens 而不是 VO：service 不认识 Cookie/HTTP，
     * "令牌怎么送到客户端"是 Controller 的活——分层干净，service 可单测。
     * ⚠️ @OperationLog 是无参标记注解（common/log 定义），不能传参。
     */
    @PostMapping("/login")
    @OperationLog
    public ApiResponse<AuthTokensResponse> login(@Valid @RequestBody LoginRequest request,
                                                 HttpServletResponse response) {
        // TODO(你)：authService.login(request) → authCookieSupport.write(response, tokens.refreshToken())
        //           → ApiResponse.success(AuthTokensResponse.from(tokens))
        throw new UnsupportedOperationException("待实现：AuthController.login");
    }

    /** 注册：成功 success(null)；用户名/邮箱重复、密码策略不合规 → 业务失败由全局异常处理统一转 400 */
    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody RegisterRequest request) {
        // TODO(你)：authService.register(request) → ApiResponse.success(null)
        throw new UnsupportedOperationException("待实现：AuthController.register");
    }

    /**
     * 刷新：无请求体，只认 httpOnly Cookie；Cookie 缺失 → UnauthorizedException → 401（§1.3）。
     * 成功后轮换出的新 refresh 要覆盖写回 Cookie（authCookieSupport.write）。
     */
    @PostMapping("/refresh")
    public ApiResponse<AuthTokensResponse> refresh(HttpServletRequest request,
                                                   HttpServletResponse response) {
        // TODO(你)：read(request).orElseThrow(...) → authService.refresh(token) → write 新值
        //           → ApiResponse.success(AuthTokensResponse.from(tokens))
        throw new UnsupportedOperationException("待实现：AuthController.refresh");
    }

    /** 登出：service 吊销 refresh token（读不到 Cookie 就跳过）；无论成败都 clear Cookie，返回 success(null) */
    @PostMapping("/logout")
    @OperationLog
    public ApiResponse<Void> logout(HttpServletRequest request,
                                    HttpServletResponse response) {
        // TODO(你)：read(request).ifPresent(authService::logout) → authCookieSupport.clear(response)
        //           → ApiResponse.success(null)
        throw new UnsupportedOperationException("待实现：AuthController.logout");
    }

    /** 当前用户：不在匿名白名单内，必须带有效 Bearer；require() 取 CurrentUser 转 VO */
    @GetMapping("/me")
    public ApiResponse<CurrentUserProfileResponse> me() {
        // TODO(你)：ApiResponse.success(CurrentUserProfileResponse.from(currentUserService.require()))
        throw new UnsupportedOperationException("待实现：AuthController.me");
    }
}
