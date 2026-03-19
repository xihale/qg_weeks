package top.xihale.repair;

import top.xihale.repair.controller.cli.AuthController;
import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.provider.cli.ScannerInputProvider;
import top.xihale.repair.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("欢迎使用宿舍报修管理系统");
        
        try (Scanner scanner = new Scanner(System.in)) {
            InputProvider inputProvider = new ScannerInputProvider(scanner);
            UserService userService = new UserService();
            AuthController authController = new AuthController(inputProvider, userService);
            authController.start();
            System.out.println("AuthController finished");
        } catch (Exception e) {
            System.err.println("系统异常退出: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
