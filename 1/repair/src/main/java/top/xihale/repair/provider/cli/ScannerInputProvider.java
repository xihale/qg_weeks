package top.xihale.repair.provider.cli;

import top.xihale.repair.provider.InputProvider;

import java.util.Scanner;

// 一个简单的输入 provider，CLI 用到的所有 scanner 逻辑都封装在这里
public final class ScannerInputProvider implements InputProvider {
  private final Scanner scanner;

  public ScannerInputProvider(Scanner scanner) {
    this.scanner = scanner;
  }

    @Override
    public int getInt(int min, int max) {
        while (true) {
            try {
                String str = scanner.nextLine().trim();
                try {
                    int i = Integer.parseInt(str);
                    if (i >= min && i <= max) {
                        return i;
                    } else {
                        System.out.printf("请输入 %d 到 %d 之间的整数: ", min, max);
                    }
                } catch (NumberFormatException e) {
                    System.out.print("输入格式错误，请输入有效的整数: ");
                }
            } catch (java.util.NoSuchElementException e) {
                System.err.println("错误：无法从标准输入读取更多数据。程序将退出。");
                System.exit(1);
            } catch (IllegalStateException e) {
                System.err.println("错误：输入读取器处于非法状态。程序将退出。");
                System.exit(1);
            }
        }
    }

    @Override
    public String getString(String regex) {
        while (true) {
            try {
                String str = scanner.nextLine().trim();
                if (regex == null || regex.isEmpty() || str.matches(regex)) {
                    return str;
                }
                System.out.print("输入格式不符合要求，请重新输入: ");
            } catch (java.util.NoSuchElementException e) {
                System.err.println("错误：无法从标准输入读取更多数据。程序将退出。");
                System.exit(1);
            } catch (IllegalStateException e) {
                System.err.println("错误：输入读取器处于非法状态。程序将退出。");
                System.exit(1);
            }
        }
    }

    public String getString(String regex, boolean allowEmpty) {
        while (true) {
            try {
                String str = scanner.nextLine().trim();
                if (allowEmpty && str.isEmpty()) {
                    return str;
                }
                if (regex == null || regex.isEmpty() || str.matches(regex)) {
                    return str;
                }
                System.out.print("输入格式不符合要求，请重新输入: ");
            } catch (java.util.NoSuchElementException e) {
                System.err.println("错误：无法从标准输入读取更多数据。程序将退出。");
                System.exit(1);
            } catch (IllegalStateException e) {
                System.err.println("错误：输入读取器处于非法状态。程序将退出。");
                System.exit(1);
            }
        }
    }

  @Override
  public void close() {
    scanner.close();
  }
}
