package top.xihale.repair.controller.cli;

import top.xihale.repair.provider.InputProvider;
import top.xihale.repair.utils.MenuUtil;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseController {

  protected final InputProvider inputProvider;
  private Route[] routes = new Route[0];
  private boolean running = true;

  protected record Route(String description, Runnable action) {
  }

  protected static Route route(String desc, Runnable act) {
    return new Route(desc, act);
  }

  protected BaseController(InputProvider inputProvider) {
      this.inputProvider = inputProvider;
  }

  protected void setRoutes(Route... routes) {
      this.routes = routes;
  }

  public void start() {
    running = true;
    while (running) {
      List<String> menuItems = new ArrayList<>();
      
      // 添加路由选项
      for (Route route : routes) {
        menuItems.add(route.description());
      }
      
      // 检查是否已经存在退出选项（避免重复）
      boolean hasExitOption = false;
      for (String item : menuItems) {
        if (item.equals(getExitOptionText())) {
          hasExitOption = true;
          break;
        }
      }
      
      // 如果还没有退出选项且子类希望添加，则添加退出选项
      if (!hasExitOption && shouldAddExitOption()) {
        menuItems.add(getExitOptionText());
      }
      
      int choice = MenuUtil.showMenuWithRetry(
          inputProvider, 
          menuItems, 
          null, 
          "输入无效，请重新输入。"
      );
      
      // 处理退出选择
      if (choice >= 0 && choice < menuItems.size() && 
          menuItems.get(choice).equals(getExitOptionText())) {
        exit();
        break;
      }
      
      // 处理路由选择（只有当choice在routes范围内时才执行）
      if (choice >= 0 && choice < routes.length) {
        routes[choice].action().run();
      }
    }
  }

  /**
   * 子类可以覆盖此方法来控制是否自动添加退出选项
   * @return 如果应该添加退出选项则返回true，否则返回false
   */
  protected boolean shouldAddExitOption() {
    return true;  // 默认行为：添加退出选项
  }

  /**
   * 子类可以覆盖此方法来自定义退出选项的文本
   * @return 退出选项的文本
   */
  protected String getExitOptionText() {
    return "退出";  // 默认退出选项文本
  }

  protected void exit() {
    running = false;
  }

}