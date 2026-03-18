package top.xihale.repair.controller.cli;

import java.util.Scanner;


public abstract class BaseController {

  private final Route[] routes;
  private final Scanner scanner;

  protected record Route(String description, Runnable action) {
  }

  protected static Route route(String desc, Runnable act) {
    return new Route(desc, act);
  }

  BaseController(Scanner scanner, Route... routes) {
      this.scanner = scanner;
      this.routes = routes;
  }

  private void printMenu() {
    for (int i = 1; i <= routes.length; ++i) {
      System.out.println(i + ". " + routes[i - 1].description);
    }
    System.out.print("Choose: ");
  }

  private void hitMenu(Integer id) {
    routes[id].action.run();
  }

  public void start() {
    printMenu();

    var id = Integer.parseInt(scanner.nextLine());
    if(id < 1 || id > routes.length) {
      start();
      return;
    }

    hitMenu(id);
  }

}
