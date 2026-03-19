package top.xihale.repair.controller.cli;

import java.util.List;
import top.xihale.repair.entity.RepairOrder;
import top.xihale.repair.entity.User;
import top.xihale.repair.enums.OrderStatusEnum;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;
import top.xihale.repair.utils.ConsoleUtil;

public final class AdminController extends AuthorizedController {

  public AdminController(
      InputProvider inputProvider,
      User user,
      UserService userService,
      RepairOrderService orderService) {
    super(inputProvider, user, userService, orderService);
    setRoutes(
        route("查看所有报修单", this::handleViewAllOrders),
        route("查看报修单详情", this::handleViewOrderDetail),
        route("更新报修单状态", this::handleUpdateOrderStatus),
        route("删除报修单", this::handleDeleteOrder),
        route("修改密码", this::handleUpdatePassword));
  }

  private void handleViewAllOrders() {
    System.out.println("--- 所有报修单 ---");
    try {
      List<RepairOrder> orders = orderService.getAllOrders();
      ConsoleUtil.printTable(
          orders,
          new String[] {"ID", "学生账号", "设备", "状态", "创建时间"},
          o ->
              new String[] {
                o.getId().toString(),
                o.getStudentAccount(),
                o.getDeviceType(),
                o.getStatus().getDesc(),
                o.getCreateTime().toString()
              });
    } catch (Exception e) {
      System.out.println("查询失败: " + e.getMessage());
    }
  }

  private void handleViewOrderDetail() {
    System.out.println("--- 查看报修单详情 ---");
    System.out.print("请输入报修单ID: ");
    int id = inputProvider.getInt(1, Integer.MAX_VALUE);
    try {
      RepairOrder order = orderService.getOrderById(id);
      if (order == null) {
        System.out.println("报修单不存在。");
        return;
      }
      System.out.println("ID: " + order.getId());
      System.out.println("学生账号: " + order.getStudentAccount());
      System.out.println("设备类型: " + order.getDeviceType());
      System.out.println("问题描述: " + order.getDescription());
      System.out.println("当前状态: " + order.getStatus().getDesc());
      System.out.println("创建时间: " + order.getCreateTime());
      System.out.println("更新时间: " + order.getUpdateTime());
    } catch (Exception e) {
      System.out.println("查询失败: " + e.getMessage());
    }
  }

  private void handleUpdateOrderStatus() {
    try {
      List<RepairOrder> orders = orderService.getAllOrders();
      RepairOrder order =
          ConsoleUtil.selectItemById(
              inputProvider,
              "更新报修单状态",
              orders,
              new String[] {"ID", "学生", "设备", "状态"},
              o ->
                  new String[] {
                    o.getId().toString(),
                    o.getStudentAccount(),
                    o.getDeviceType(),
                    o.getStatus().getDesc()
                  },
              RepairOrder::getId,
              "请选择要更新的报修单ID");

      if (order == null) return;

      System.out.println("当前状态: " + order.getStatus().getDesc());
      System.out.println("请选择新状态: 0.待处理 1.处理中 2.已完成 3.已取消");
      System.out.print("请输入状态编号: ");
      int statusCode = inputProvider.getInt(0, 3);
      OrderStatusEnum newStatus = OrderStatusEnum.fromCode(statusCode);

      boolean success = orderService.updateOrderStatus(order.getId(), newStatus);
      if (success) {
        System.out.println("报修单状态更新成功。");
      } else {
        System.out.println("状态更新失败。");
      }
    } catch (Exception e) {
      System.out.println("操作失败: " + e.getMessage());
    }
  }

  private void handleDeleteOrder() {
    try {
      List<RepairOrder> orders = orderService.getAllOrders();
      RepairOrder order =
          ConsoleUtil.selectItemById(
              inputProvider,
              "删除报修单",
              orders,
              new String[] {"ID", "学生", "设备", "状态"},
              o ->
                  new String[] {
                    o.getId().toString(),
                    o.getStudentAccount(),
                    o.getDeviceType(),
                    o.getStatus().getDesc()
                  },
              RepairOrder::getId,
              "请选择要删除的报修单ID");

      if (order == null) return;

      System.out.print("确认要删除该报修单吗？(y/N): ");
      String confirm = inputProvider.getString(".*", true);
      if ("y".equalsIgnoreCase(confirm) || "yes".equalsIgnoreCase(confirm)) {
        orderService.deleteOrder(order.getId());
        System.out.println("报修单已删除。");
      } else {
        System.out.println("已取消删除。");
      }
    } catch (Exception e) {
      System.out.println("操作失败: " + e.getMessage());
    }
  }
}
