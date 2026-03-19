package top.xihale.repair.utils;

// 弃用预想的 AES256 salt 方案，改用 BCrypt
import org.mindrot.jbcrypt.BCrypt;

public final class PasswordUtil {

  private PasswordUtil() {
  }

  public static String hash(String password) {
    return BCrypt.hashpw(password, BCrypt.gensalt());
  }

  public static boolean check(String password, String hashedPassword) {
    try {
      return BCrypt.checkpw(password, hashedPassword);
    } catch (Exception e) {
      return false;
    }
  }
}
