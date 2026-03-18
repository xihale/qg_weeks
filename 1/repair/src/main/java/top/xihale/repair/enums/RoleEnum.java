package top.xihale.repair.enums;

import com.mybatisflex.annotation.EnumValue;
import top.xihale.repair.exception.GeneralException;

public enum RoleEnum {

    STUDENT(1, "学生"),
    ADMIN(2, "维修人员");

    // @EnumValue 告诉 MyBatis-Flex：把这个属性存入数据库，查出来时也根据这个属性匹配枚举
    @EnumValue
    private final Integer code;
    private final String identity;

    RoleEnum(Integer code, String identity) {
        this.code = code;
        this.identity = identity;
    }

    public Integer getCode() {
        return code;
    }

    public String getIdentity() {
        return identity;
    }

    // 实用方法：根据用户输入的数字获取对应的枚举（注册时会用到）
    public static RoleEnum fromCode(Integer code) {
        for (RoleEnum role : RoleEnum.values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        throw new GeneralException("Unknown role code: " + code);
    }
}