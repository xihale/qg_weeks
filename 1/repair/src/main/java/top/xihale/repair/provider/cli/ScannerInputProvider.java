package top.xihale.repair.provider.cli;

import top.xihale.repair.provider.InputProvider;

import java.util.Scanner;

public final class ScannerInputProvider implements InputProvider {
    private final Scanner scanner;

    public ScannerInputProvider(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public int getInt(int min, int max) {
        while (true) {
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
        }
    }

    @Override
    public String getString(String regex) {
        while (true) {
            String str = scanner.nextLine().trim();
            if (regex == null || regex.isEmpty() || str.matches(regex)) {
                return str;
            }
            System.out.print("输入格式不符合要求，请重新输入: ");
        }
    }

    public String getString(String regex, boolean allowEmpty) {
        while (true) {
            String str = scanner.nextLine().trim();
            if (allowEmpty && str.isEmpty()) {
                return str;
            }
            if (regex == null || regex.isEmpty() || str.matches(regex)) {
                return str;
            }
            System.out.print("输入格式不符合要求，请重新输入: ");
        }
    }

    @Override
    public void close() {
        scanner.close();
    }
}
