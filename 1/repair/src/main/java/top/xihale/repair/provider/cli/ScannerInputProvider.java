package top.xihale.repair.provider.cli;

import top.xihale.repair.provider.InputProvider;

import java.util.Scanner;

public final class ScannerInputProvider implements InputProvider {
    private Scanner scanner;

    @Override
    public int getInt(int min, int max) {
        var i = Integer.parseInt(getString("\\d"));
        if (!(min <= i && i <= max)) {
            throw new IllegalArgumentException();
        }
        return i;
    }

    @Override
    public String getString(String regex) {
        var str = scanner.nextLine();
        if(!str.matches(regex)) {
            throw new IllegalArgumentException();
        }
        return str;
    }

    @Override
    public void close() {
        scanner.close();
    }
}
