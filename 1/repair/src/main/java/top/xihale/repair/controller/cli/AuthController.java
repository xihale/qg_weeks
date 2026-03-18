package top.xihale.repair.controller.cli;

import top.xihale.repair.entity.User;
import top.xihale.repair.enums.RoleEnum;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;

public final class AuthController extends BaseController {

  private final UserService userService;
  private final RepairOrderService orderService = new RepairOrderService();

  public AuthController(InputProvider inputProvider, UserService userService) {
    super(inputProvider);
    this.userService = userService;
    setRoutes(
        route("登录", this::handleLogin),
        route("注册", this::handleRegister),
        route("退出", this::handleExit)
    );
  }

  private void handleLogin() {
    System.out.println("--- 登录 ---");
    System.out.print("请输入账号(4-20位字符): ");
    String account = inputProvider.getString("^[a-zA-Z0-9_]{4,20}$", false);
    System.out.print("请输入密码(至少6位): ");
    String password = inputProvider.getString("^.{6,}$", false);

    try {
      User user = userService.login(account, password);
      System.out.println("登录成功！欢迎 " + user.getAccount());
      
      if (user.getRole() == RoleEnum.STUDENT) {
        new StudentController(inputProvider, user, userService, orderService).start();
      } else if (user.getRole() == RoleEnum.ADMIN) {
        new AdminController(inputProvider, user, userService, orderService).start();
      }
    } catch (Exception e) {
      System.out.println("登录失败: " + e.getMessage());
    }
  }

  private void handleRegister() {
    System.out.println("--- 注册 ---");
    System.out.print("请选择角色 (1.学生 2.维修人员): ");
    int roleCode = inputProvider.getInt(1, 2);

    RoleEnum role;
    try {
      role = RoleEnum.fromCode(roleCode);
    } catch (Exception e) {
      System.out.println("无效的角色选择。");
      return;
    }

    String accountRegex = role == RoleEnum.STUDENT ? "^(3125|3225)\\d{6}$" : "^0025\\d{6}$";
    String roleName = role == RoleEnum.STUDENT ? "学号" : "工号";
    String accountPrompt = role == RoleEnum.STUDENT ? "(前缀3125/3225, 10位数字)" : "(前缀0025, 10位数字)";

    System.out.print("请输入" + roleName + accountPrompt + ": ");
    String account = inputProvider.getString(accountRegex, false);

    System.out.print("请输入密码(至少6位): ");
    String password = inputProvider.getString("^.{6,}$", false);
    System.out.print("请输入确认密码: ");
    String confirmPassword = inputProvider.getString("^.{6,}$", false);

    if (!password.equals(confirmPassword)) {
      System.out.println("两次密码输入不一致。");
      return;
    }

    System.out.print("请输入手机号: ");
    String phone = inputProvider.getString("^1[3-9]\\d{9}$", false);

    String building = "";
    String room = "";
    if (role == RoleEnum.STUDENT) {
      System.out.print("请输入宿舍楼栋(例如A1): ");
      building = inputProvider.getString("^[a-zA-Z0-9#-]{1,20}$", false);
      System.out.print("请输入房间号(例如101): ");
      room = inputProvider.getString("^[a-zA-Z0-9#-]{1,20}$", false);
    }

    try {
      userService.register(account, password, phone, role, building, room);
      System.out.println("注册成功！请登录。");
    } catch (Exception e) {
      System.out.println("注册失败: " + e.getMessage());
    }
  }

  private void handleExit() {
    System.out.println("感谢使用，再见！");
    exit();
  }

}
