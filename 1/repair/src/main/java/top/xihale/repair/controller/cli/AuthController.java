package top.xihale.repair.controller.cli;

import java.util.Scanner;

public final class AuthController extends BaseController {

  AuthController(Scanner scanner) {
    super(scanner,
        route("登录", AuthController::handleLogin),
        route("注册", AuthController::handleRegister),
        route("退出", AuthController::handleExit));
  }

  private static void handleLogin() {
  }

  private static void handleRegister() {
  }

  private static void handleExit() {
  }

}
