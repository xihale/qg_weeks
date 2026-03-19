package top.xihale.repair.test;

import com.mybatisflex.core.query.QueryWrapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import top.xihale.repair.controller.cli.AuthController;
import top.xihale.repair.enums.OrderStatusEnum;
import top.xihale.repair.mock.MockInputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;
import top.xihale.repair.utils.MyBatisUtil;

import static org.junit.jupiter.api.Assertions.*;
import static top.xihale.repair.entity.table.UserTableDef.USER;
import static top.xihale.repair.entity.table.RepairOrderTableDef.REPAIR_ORDER;

class FullWorkflowIntegrationTest {

    @Test
    @DisplayName("系统全流程集成测试：从注册、报修到管理员处理")
    void testSystemFullWorkflow() {
        // 1. 数据清理
        MyBatisUtil.getUserMapper().deleteByQuery(QueryWrapper.create().where(USER.ACCOUNT.eq("3125000001")));
        MyBatisUtil.getRepairOrderMapper().deleteByQuery(QueryWrapper.create().where(REPAIR_ORDER.STUDENT_ACCOUNT.eq("3125000001")));

        UserService userService = new UserService();
        RepairOrderService orderService = new RepairOrderService();
        MockInputProvider mockInput = new MockInputProvider();

        // --- 流程 A: 学生注册 ---
        mockInput.addNext(2, 1); // 注册 -> 学生
        mockInput.addNext("3125000001"); // 账号
        mockInput.addNext("123456", "123456"); // 密码
        mockInput.addNext("13812345678"); // 手机
        mockInput.addNext("A1", "101"); // 宿舍
        
        // --- 流程 B: 学生登录并操作 ---
        mockInput.addNext(1); // 登录
        mockInput.addNext("3125000001", "123456"); // 账号密码
        mockInput.addNext(2); // 2. 创建报修单
        mockInput.addNext("空调", "不制冷，漏水"); // 设备, 描述
        mockInput.addNext(3); // 3. 查看报修记录
        mockInput.addNext(7); // 7. 退出学生系统
        
        // --- 流程 C: 管理员登录并处理 ---
        // 先手动创建一个管理员 (为了简化，直接在数据库层面确保存在一个管理员)
        MyBatisUtil.getUserMapper().deleteByQuery(QueryWrapper.create().where(USER.ACCOUNT.eq("0025000001")));
        userService.register("0025000001", "admin123", "13900001111", top.xihale.repair.enums.RoleEnum.ADMIN, "", "");

        mockInput.addNext(1); // 登录
        mockInput.addNext("0025000001", "admin123"); // 账号密码
        mockInput.addNext(1); // 1. 查看所有报修单 (ConsoleUtil 打印表格)
        mockInput.addNext(3); // 3. 更新报修单状态
        mockInput.addNext(1); // 选择 ID 为 1 的订单 (假设是刚才创建的第一个)
        mockInput.addNext(1); // 设置新状态为 1 (处理中)
        mockInput.addNext(6); // 6. 退出管理员系统
        
        // --- 流程 D: 彻底退出 ---
        mockInput.addNext(3); // 3. 退出系统

        // 执行
        AuthController authController = new AuthController(mockInput, userService);
        authController.start();

        // --- 结果验证 ---
        var orders = orderService.getOrdersByStudent("3125000001");
        assertFalse(orders.isEmpty(), "学生应该有一条报修记录");
        assertEquals(OrderStatusEnum.PROCESSING, orders.get(0).getStatus(), "报修单状态应被管理员更新为 '处理中'");
        
        System.out.println("[SUCCESS] 系统全流程集成测试通过！数据流完整且状态机运行正常。");
    }
}
