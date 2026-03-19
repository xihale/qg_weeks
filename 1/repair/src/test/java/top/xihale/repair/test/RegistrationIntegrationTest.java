package top.xihale.repair.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import top.xihale.repair.controller.cli.AuthController;
import top.xihale.repair.mock.MockInputProvider;
import top.xihale.repair.service.UserService;
import com.mybatisflex.core.query.QueryWrapper;
import top.xihale.repair.entity.table.UserTableDef;
import top.xihale.repair.utils.MyBatisUtil;

import static top.xihale.repair.entity.table.UserTableDef.USER;

class RegistrationIntegrationTest {

    @Test
    @DisplayName("集成测试：连接真实数据库测试注册全流程")
    void testRegistrationIntegration() {
        // 1. 初始化真实的 UserService
        UserService realService = new UserService();
        
        // 2. 清理测试数据（确保 3125000001 不存在，否则注册会报错“账号已存在”）
        MyBatisUtil.getUserMapper().deleteByQuery(
            QueryWrapper.create().where(USER.ACCOUNT.eq("3125000001"))
        );

        MockInputProvider mockInput = new MockInputProvider();
        // 1. 注册 -> 学生
        mockInput.addNext(2, 1); 
        // 2. 账号 (错, 错, 对)
        mockInput.addNext("123", "31250001", "3125000001");
        // 3. 密码 (对, 对)
        mockInput.addNext("123456", "123456");
        // 4. 手机 (错, 对)
        mockInput.addNext("110", "13812345678");
        // 5. 宿舍
        mockInput.addNext("A1", "101");
        // 6. 退出系统
        mockInput.addNext(3);

        System.out.println("--- 开始执行控制器（真实数据库模式） ---");
        AuthController authController = new AuthController(mockInput, realService);
        authController.start();

        System.out.println("--- 验证数据库结果 ---");
        boolean exists = realService.isAccountExists("3125000001");
        if (exists) {
            System.out.println("[PASS] 成功在数据库中找到注册的账号：3125000001");
        } else {
            throw new RuntimeException("[FAIL] 数据库中未找到新注册的账号！");
        }
    }
}
