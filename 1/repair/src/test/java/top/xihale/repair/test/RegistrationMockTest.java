package top.xihale.repair.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import top.xihale.repair.controller.cli.AuthController;
import top.xihale.repair.mock.MockInputProvider;
import top.xihale.repair.service.UserService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class RegistrationMockTest {

    @Test
    @DisplayName("测试注册流程：包含角色选择、正则校验拦截、Mock服务调用")
    void testRegistrationFlow() {
        MockInputProvider mockInput = new MockInputProvider();
        // 1. 注册 -> 学生
        mockInput.addNext(2, 1); 
        // 2. 账号 (错, 错, 对)
        mockInput.addNext("123", "31250001", "3125000001");
        // 3. 密码 (错, 对, 对)
        mockInput.addNext("12345", "123456", "123456");
        // 4. 手机 (错, 对)
        mockInput.addNext("110", "13812345678");
        // 5. 宿舍
        mockInput.addNext("A1", "101");
        // 6. 退出
        mockInput.addNext(3);

        UserService mockService = Mockito.mock(UserService.class);
        when(mockService.isAccountExists(anyString())).thenReturn(false);

        AuthController authController = new AuthController(mockInput, mockService);
        authController.start();

        // 验证 Mockito
        verify(mockService, times(1)).register(
            eq("3125000001"), 
            anyString(), 
            eq("13812345678"), 
            any(), 
            eq("A1"), 
            eq("101")
        );
    }
}
