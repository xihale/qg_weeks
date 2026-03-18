package top.xihale.repair.utils;

import top.xihale.repair.provider.InputProvider;

import java.util.List;
import java.util.function.Function;

public final class ConsoleUtil {

    private ConsoleUtil() {}

    /**
     * 打印表格
     */
    public static <T> void printTable(List<T> items, String[] headers, Function<T, String[]> rowMapper) {
        if (items == null || items.isEmpty()) {
            System.out.println("暂无数据。");
            return;
        }

        // 计算每列最大宽度
        int colCount = headers.length;
        int[] colWidths = new int[colCount];
        for (int i = 0; i < colCount; i++) {
            colWidths[i] = getRealLength(headers[i]);
        }

        for (T item : items) {
            String[] row = rowMapper.apply(item);
            for (int i = 0; i < colCount; i++) {
                colWidths[i] = Math.max(colWidths[i], getRealLength(row[i]));
            }
        }

        // 打印表头
        printSeparator(colWidths);
        printRow(headers, colWidths);
        printSeparator(colWidths);

        // 打印数据行
        for (T item : items) {
            printRow(rowMapper.apply(item), colWidths);
        }
        printSeparator(colWidths);
    }

    /**
     * 打印表格并让用户通过ID选择一个项，包含错误重试机制
     */
    public static <T> T selectItemById(
            InputProvider inputProvider,
            String title,
            List<T> items,
            String[] headers,
            Function<T, String[]> rowMapper,
            Function<T, Integer> idGetter,
            String prompt
    ) {
        if (items == null || items.isEmpty()) {
            System.out.println("没有可选择的项。");
            return null;
        }

        while (true) {
            System.out.println("--- " + title + " ---");
            printTable(items, headers, rowMapper);
            System.out.print(prompt + " (输入0取消): ");
            int selectedId = inputProvider.getInt(0, Integer.MAX_VALUE);
            
            if (selectedId == 0) return null;

            for (T item : items) {
                if (idGetter.apply(item).equals(selectedId)) {
                    return item;
                }
            }
            System.out.println("错误：无效的编号 " + selectedId + "，请重新选择。");
        }
    }

    private static void printRow(String[] columns, int[] widths) {
        StringBuilder sb = new StringBuilder("| ");
        for (int i = 0; i < columns.length; i++) {
            sb.append(padRight(columns[i], widths[i])).append(" | ");
        }
        System.out.println(sb);
    }

    private static void printSeparator(int[] widths) {
        StringBuilder sb = new StringBuilder("+");
        for (int width : widths) {
            sb.append("-".repeat(width + 2)).append("+");
        }
        System.out.println(sb);
    }

    private static String padRight(String s, int n) {
        int realLen = getRealLength(s);
        return s + " ".repeat(Math.max(0, n - realLen));
    }

    private static int getRealLength(String s) {
        if (s == null) return 0;
        int len = 0;
        for (int i = 0; i < s.length(); i++) {
            // 简单的中文字符长度判断（假设中文字符占2个空格宽度）
            if (s.charAt(i) > 255) len += 2;
            else len += 1;
        }
        return len;
    }
}
