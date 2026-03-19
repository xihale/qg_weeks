package top.xihale.repair.controller.cli;

import top.xihale.repair.entity.User;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;

/** 授权用户的通用控制器基类，承载学生和管理员的共同逻辑。 */
public abstract class AuthorizedController extends BaseController {

  protected final UserService userService;
  protected final RepairOrderService orderService;
  protected final User currentUser;

  protected AuthorizedController(
      InputProvider inputProvider,
      User user,
      UserService userService,
      RepairOrderService orderService) {
    super(inputProvider);
    this.currentUser = user;
    this.userService = userService;
    this.orderService = orderService;
  }

  protected void handleUpdatePassword() {
    System.out.println("--- 修改密码 ---");
    System.out.print("请输入原密码: ");
    String oldPwd =
        inputProvider.getString(top.xihale.repair.utils.ValidationUtil.REGEX_PASSWORD, false);
    System.out.print("请输入新密码(至少6位): ");
    String newPwd =
        inputProvider.getString(top.xihale.repair.utils.ValidationUtil.REGEX_PASSWORD, false);
    System.out.print("请确认新密码: ");
    String confirmPwd =
        inputProvider.getString(top.xihale.repair.utils.ValidationUtil.REGEX_PASSWORD, false);

    if (!newPwd.equals(confirmPwd)) {
      System.out.println("两次新密码输入不一致。");
      return;
    }

    try {
      boolean success = userService.changePassword(currentUser.getId(), oldPwd, newPwd);
      if (success) {
        System.out.println("密码修改成功。请重新登录。");
        exit(); // 返回上一级（通常是 AuthController）
      } else {
        System.out.println("修改失败。");
      }
    } catch (Exception e) {
      System.out.println("操作失败: " + e.getMessage());
    }
  }

  @Override
  protected void exit() {
    System.out.println("返回上一级...");
    super.exit();
  }
}
