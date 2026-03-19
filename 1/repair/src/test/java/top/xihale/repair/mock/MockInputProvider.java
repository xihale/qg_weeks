package top.xihale.repair.mock;

import top.xihale.repair.provider.InputProvider;
import java.util.LinkedList;
import java.util.Queue;

public class MockInputProvider implements InputProvider {
    private final Queue<Object> inputs = new LinkedList<>();

    public void addNext(Object... args) {
        for (Object arg : args) {
            inputs.add(arg);
        }
    }

    @Override
    public int getInt(int min, int max) {
        while (true) {
            if (inputs.isEmpty()) throw new RuntimeException("No more mock input for getInt");
            Object val = inputs.poll();
            System.out.println(val); // 模拟用户输入并回显
            if (val instanceof Integer i) {
                if (i >= min && i <= max) return i;
            }
            System.out.printf("请输入 %d 到 %d 之间的整数: ", min, max);
        }
    }

    @Override
    public String getString(String regex) {
        return getString(regex, false);
    }

    @Override
    public String getString(String regex, boolean allowEmpty) {
        while (true) {
            if (inputs.isEmpty()) throw new RuntimeException("No more mock input for getString");
            String val = String.valueOf(inputs.poll());
            System.out.println(val); // 模拟用户输入并回显
            if ((allowEmpty && val.isEmpty()) || regex == null || val.matches(regex)) {
                return val;
            }
            System.out.print("输入格式不符合要求，请重新输入: ");
        }
    }

    @Override
    public void close() {}
}
