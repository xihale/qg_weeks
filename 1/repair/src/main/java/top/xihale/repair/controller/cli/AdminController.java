package top.xihale.repair.controller.cli;

import java.util.Scanner;

public final class AdminController extends BaseController {

  public AdminController(Scanner scanner) {
    super(scanner,
        route("查看所有报修单", AdminController::handleViewAllOrders),
        route("查看报修单详情", AdminController::handleViewOrderDetail),
        route("更新报修单状态", AdminController::handleUpdateOrderStatus),
        route("删除报修单", AdminController::handleDeleteOrder),
        route("修改密码", AdminController::handleUpdatePassword),
        route("退出", AdminController::handleExit));
  }

  private static void handleViewAllOrders() {
  }

  private static void handleViewOrderDetail() {
  }

  private static void handleUpdateOrderStatus() {
  }

  private static void handleDeleteOrder() {
  }

  private static void handleUpdatePassword() {
  }

  private static void handleExit() {
  }
}
