package top.xihale.repair.utils;

import org.mindrot.jbcrypt.BCrypt;

/**
 * 密码工具类，使用 BCrypt 算法进行加盐哈希
 */
public final class PasswordUtil {

    private PasswordUtil() {}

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
