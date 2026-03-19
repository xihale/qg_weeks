package top.xihale.repair.exception;

// 预计添加更多 exception 细分
// 因为预想是区分 程序可以自动处理、恢复的；需要用户手动处理、重试的；无法处理、需要给开发者的 等

public class GeneralException extends RuntimeException {
  public GeneralException(String message) {
    super(message);
  }
}
