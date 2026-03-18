package top.xihale.repair.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;
import top.xihale.repair.enums.RoleEnum;

@Data
@Table("sys_user")
public class User {
    @Id(keyType = KeyType.Auto)
    private Integer id;
    private String account;
    private String hashedPassword;
    private String phoneNumber;

    private RoleEnum role;

    private String building;
    private String room;

    public User(String account, String hashedPassword, String phoneNumber, RoleEnum role, String building, String room) {
    }
}