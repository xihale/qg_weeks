package top.xihale.repair.controller.cli;

import java.util.List;
import top.xihale.repair.entity.RepairOrder;
import top.xihale.repair.entity.User;
import top.xihale.repair.enums.OrderStatusEnum;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;
import top.xihale.repair.utils.ConsoleUtil;
import top.xihale.repair.utils.ValidationUtil;

public final class StudentController extends AuthorizedController {

  public StudentController(
      InputProvider inputProvider,
      User user,
      UserService userService,
      RepairOrderService orderService) {
    super(inputProvider, user, userService, orderService);
    setRoutes(
        route("绑定/修改宿舍", this::handleBindDormitory),
        route("创建报修单", this::handleCreateOrder),
        route("查看我的报修记录", this::handleViewMyOrders),
        route("取消报修单", this::handleCancelOrder),
        route("更新个人信息", this::handleUpdateUserInfo),
        route("修改密码", this::handleUpdatePassword));
  }

  private void handleBindDormitory() {
    System.out.println("--- 绑定/修改宿舍 ---");
    System.out.print("请输入新的楼栋(例如A1): ");
    String building = inputProvider.getString(ValidationUtil.REGEX_BUILDING, false);
    System.out.print("请输入新的房间号(例如101): ");
    String room = inputProvider.getString(ValidationUtil.REGEX_ROOM, false);

    try {
      userService.updateUserInfo(currentUser.getId(), currentUser.getPhoneNumber(), building, room);
      currentUser.setBuilding(building);
      currentUser.setRoom(room);
      System.out.println("宿舍信息更新成功。");
    } catch (Exception e) {
      System.out.println("更新失败: " + e.getMessage());
    }
  }

  private void handleCreateOrder() {
    System.out.println("--- 创建报修单 ---");
    if (currentUser.getBuilding() == null
        || currentUser.getRoom() == null
        || currentUser.getBuilding().isEmpty()
        || currentUser.getRoom().isEmpty()) {
      System.out.println("请先绑定宿舍信息。");
      return;
    }

    System.out.print("请输入设备类型(例如: 空调/水管/门窗等): ");
    String deviceType = inputProvider.getString(".+", false);
    System.out.print("请输入问题描述: ");
    String description = inputProvider.getString(".+", false);

    try {
      orderService.createOrder(currentUser.getAccount(), deviceType, description);
      System.out.println("报修单创建成功。");
    } catch (Exception e) {
      System.out.println("创建失败: " + e.getMessage());
    }
  }

  private void handleViewMyOrders() {
    System.out.println("--- 我的报修记录 ---");
    try {
      List<RepairOrder> orders = orderService.getOrdersByStudent(currentUser.getAccount());
      ConsoleUtil.printTable(
          orders,
          new String[] {"ID", "设备", "状态", "创建时间"},
          o ->
              new String[] {
                o.getId().toString(),
                o.getDeviceType(),
                o.getStatus().getDesc(),
                o.getCreateTime().toString()
              });
    } catch (Exception e) {
      System.out.println("查询失败: " + e.getMessage());
    }
  }

  private void handleCancelOrder() {
    try {
      List<RepairOrder> orders = orderService.getOrdersByStudent(currentUser.getAccount());
      // 只能取消待处理的订单
      List<RepairOrder> pendingOrders =
          orders.stream().filter(o -> o.getStatus() == OrderStatusEnum.PENDING).toList();

      RepairOrder order =
          ConsoleUtil.selectItemById(
              inputProvider,
              "取消报修单",
              pendingOrders,
              new String[] {"ID", "设备", "状态", "创建时间"},
              o ->
                  new String[] {
                    o.getId().toString(),
                    o.getDeviceType(),
                    o.getStatus().getDesc(),
                    o.getCreateTime().toString()
                  },
              RepairOrder::getId,
              "请选择要取消的报修单ID");

      if (order == null) return;

      boolean success = orderService.cancelOrder(order.getId(), currentUser.getAccount());
      if (success) {
        System.out.println("报修单已取消。");
      } else {
        System.out.println("取消失败。");
      }
    } catch (Exception e) {
      System.out.println("操作失败: " + e.getMessage());
    }
  }

  private void handleUpdateUserInfo() {
    System.out.println("--- 更新个人信息 ---");
    System.out.print("请输入新手机号(留空保持不变): ");
    String phone = inputProvider.getString("^(" + ValidationUtil.REGEX_PHONE_NUMBER + ")?$", true);
    System.out.print("请输入新楼栋(留空保持不变): ");
    String building = inputProvider.getString("^(" + ValidationUtil.REGEX_BUILDING + ")?$", true);
    System.out.print("请输入新房间号(留空保持不变): ");
    String room = inputProvider.getString("^(" + ValidationUtil.REGEX_ROOM + ")?$", true);

    try {
      boolean updated = userService.updateUserInfo(currentUser.getId(), phone, building, room);
      if (updated) {
        if (!phone.isEmpty()) currentUser.setPhoneNumber(phone);
        if (!building.isEmpty()) currentUser.setBuilding(building);
        if (!room.isEmpty()) currentUser.setRoom(room);
        System.out.println("个人信息更新成功。");
      } else {
        System.out.println("更新失败。");
      }
    } catch (Exception e) {
      System.out.println("操作失败: " + e.getMessage());
    }
  }
}
