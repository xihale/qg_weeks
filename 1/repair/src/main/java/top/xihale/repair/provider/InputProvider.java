package top.xihale.repair.provider;

// 预想是之后 web 也可以实现一个 web input provider, 所以这里抽象了一层
// 不过这里没有细想，目前只取到一个统一规范用到的输入逻辑的作用，之后可能要推掉

public interface InputProvider {
  int getInt(int min, int max);

  String getString(String regex);

  String getString(String regex, boolean allowEmpty);

  void close();
}
