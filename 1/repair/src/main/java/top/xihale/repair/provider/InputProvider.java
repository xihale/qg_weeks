package top.xihale.repair.provider;

public interface InputProvider {
    int getInt(int min, int max);
    String getString(String regex);

    void close();
}
