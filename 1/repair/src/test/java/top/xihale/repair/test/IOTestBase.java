package top.xihale.repair.test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public abstract class IOTestBase {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    protected void setupOutput() {
        System.setOut(new PrintStream(outContent));
    }

    protected void restoreOutput() {
        System.setOut(originalOut);
    }

    protected String getOutput() {
        return outContent.toString();
    }

    protected void clearOutput() {
        outContent.reset();
    }
}
