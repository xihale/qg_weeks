package top.xihale.repair.controller.cli;

import top.xihale.repair.entity.User;
import top.xihale.repair.enums.RoleEnum;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.service.RepairOrderService;
import top.xihale.repair.service.UserService;
import top.xihale.repair.utils.MenuUtil;
import top.xihale.repair.utils.ValidationUtil;

public final class AuthController extends BaseController {

  private final UserService userService;
  private final RepairOrderService orderService = new RepairOrderService();

    public AuthController(InputProvider inputProvider, UserService userService) {
        super(inputProvider);
        this.userService = userService;
        setRoutes(
            route("登录", this::handleLogin),
            route("注册", this::handleRegister)
        );
    }

  private void handleLogin() {
    System.out.println("--- 登录 ---");
    System.out.print("请输入账号(4-20位字符): ");
    String account = inputProvider.getString(ValidationUtil.REGEX_ACCOUNT, false);
    System.out.print("请输入密码(至少6位): ");
    String password = inputProvider.getString(ValidationUtil.REGEX_PASSWORD, false);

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
    var roleOptions = java.util.List.of("学生", "维修人员");
    int roleChoice = MenuUtil.showMenuAndGetChoice(inputProvider, roleOptions, "取消");
    
    // 如果用户选择取消
    if (roleChoice == -1) {
      return;
    }
    
    RoleEnum role = roleChoice == 0 ? RoleEnum.STUDENT : RoleEnum.ADMIN;

    String accountRegex = ValidationUtil.getIdRegexForRole(role);
    String roleName = ValidationUtil.getIdNameForRole(role);
    String accountPrompt = ValidationUtil.getIdPromptForRole(role);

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
    String phone = inputProvider.getString(ValidationUtil.REGEX_PHONE_NUMBER, false);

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
