package top.xihale.repair.utils;

import top.xihale.repair.provider.InputProvider;

import java.util.Arrays;
import java.util.List;

/**
 * 菜单工具类，提供菜单显示和选择功能
 */
public final class MenuUtil {

    private MenuUtil() {
        // 防止实例化
    }

    /**
     * 显示菜单并获取用户选择
     * 
     * @param inputProvider 输入提供者
     * @param menuItems 菜单项描述列表
     * @param exitOption 退出选项的描述（如"退出"）
     * @return 用户选择的索引（0-based），如果选择退出则返回-1
     */
    public static int showMenuAndGetChoice(InputProvider inputProvider, List<String> menuItems, String exitOption) {
        if (menuItems == null || menuItems.isEmpty()) {
            System.out.println("没有可用的菜单项。");
            return -1;
        }

        // 创建包含退选项的完整菜单列表
        var fullMenu = new java.util.ArrayList<>(menuItems);
        fullMenu.add(exitOption);

        while (true) {
            printMenu(fullMenu);
            int choice = inputProvider.getInt(1, fullMenu.size());
            
            // 如果选择了最后一项（退出选项）
            if (choice == fullMenu.size()) {
                return -1;  // 返回-1表示退出
            }
            
            // 返回选择的索引（0-based）
            return choice - 1;
        }
    }

    /**
     * 显示菜单并获取用户选择（带错误重试机制）
     * 
     * @param inputProvider 输入提供者
     * @param menuItems 菜单项描述列表
     * @param exitOption 退出选项的描述（如"退出"）
     * @param errorMessage 错误提示消息
     * @return 用户选择的索引（0-based），如果选择退出则返回-1
     */
    public static int showMenuWithRetry(InputProvider inputProvider, List<String> menuItems, String exitOption, String errorMessage) {
        if (menuItems == null || menuItems.isEmpty()) {
            System.out.println("没有可用的菜单项。");
            return -1;
        }

        // 创建包含退选项的完整菜单列表
        var fullMenu = new java.util.ArrayList<>(menuItems);
        if (exitOption != null) {
            fullMenu.add(exitOption);
        }

        while (true) {
            printMenu(fullMenu);
            try {
                int choice = inputProvider.getInt(1, fullMenu.size());
                
                // 如果选择了最后一项（退出选项）
                if (exitOption != null && choice == fullMenu.size()) {
                    return -1;  // 返回-1表示退出
                }
                
                // 返回选择的索引（0-based）
                return choice - 1;
            } catch (Exception e) {
                System.out.println(errorMessage != null ? errorMessage : "输入无效，请重新输入。");
            }
        }
    }

    /**
     * 显示菜单并获取用户选择（不包含额外的退出选项）
     * 
     * @param inputProvider 输入提供者
     * @param menuItems 菜单项描述列表
     * @param errorMessage 错误提示消息
     * @return 用户选择的索引（0-based）
     */
    public static int showMenu(InputProvider inputProvider, List<String> menuItems, String errorMessage) {
        if (menuItems == null || menuItems.isEmpty()) {
            System.out.println("没有可用的菜单项。");
            return -1;
        }

        while (true) {
            printMenu(menuItems);
            try {
                int choice = inputProvider.getInt(1, menuItems.size());
                // 返回选择的索引（0-based）
                return choice - 1;
            } catch (Exception e) {
                System.out.println(errorMessage != null ? errorMessage : "输入无效，请重新输入。");
            }
        }
    }

    /**
     * 打印菜单
     * 
     * @param menuItems 菜单项列表
     */
    private static void printMenu(List<String> menuItems) {
        System.out.println("=================================");
        for (int i = 0; i < menuItems.size(); i++) {
            System.out.println((i + 1) + ". " + menuItems.get(i));
        }
        System.out.println("=================================");
        System.out.print("请选择: ");
    }

    /**
     * 显示简单的确认菜单（是/否）
     * 
     * @param inputProvider 输入提供者
     * @param prompt 提示信息
     * @return true如果用户选择是，false如果用户选择否
     */
    public static boolean showConfirmMenu(InputProvider inputProvider, String prompt) {
        var options = java.util.List.of("是", "否");
        while (true) {
            System.out.println("--- " + prompt + " ---");
            printMenu(options);
            try {
                int choice = inputProvider.getInt(1, options.size());
                return choice == 1;  // 选择第一项（是）返回true
            } catch (Exception e) {
                System.out.println("输入无效，请输入1或2。");
            }
        }
    }
}