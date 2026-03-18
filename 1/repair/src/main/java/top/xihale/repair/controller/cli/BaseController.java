package top.xihale.repair.controller.cli;

import top.xihale.repair.provider.InputProvider;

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

  private void printMenu() {
    System.out.println("=================================");
    for (int i = 1; i <= routes.length; ++i) {
      System.out.println(i + ". " + routes[i - 1].description());
    }
    System.out.println("=================================");
    System.out.print("请选择: ");
  }

  private void hitMenu(int id) {
    routes[id - 1].action().run();
  }

  public void start() {
    running = true;
    while (running) {
      printMenu();
      int id = inputProvider.getInt(1, routes.length);
      hitMenu(id);
    }
  }

  protected void exit() {
    running = false;
  }

}
