package top.xihale.repair.controller.cli;

import java.util.Scanner;

public final class StudentController extends BaseController {

  public StudentController(Scanner scanner) {
    super(scanner,
        route("绑定/修改宿舍", StudentController::handleBindDormitory),
        route("创建报修单", StudentController::handleCreateOrder),
        route("查看我的报修记录", StudentController::handleViewMyOrders),
        route("取消报修单", StudentController::handleCancelOrder),
        // TODO 更新个人信息 route
        route("修改密码", StudentController::handleUpdatePassword),
        route("退出", StudentController::handleExit));
  }

  private static void handleBindDormitory() {
  }

  private static void handleCreateOrder() {
  }

  private static void handleViewMyOrders() {
  }

  private static void handleCancelOrder() {
  }

  private static void handleUpdatePassword() {
  }

  private static void handleExit() {
  }
}
