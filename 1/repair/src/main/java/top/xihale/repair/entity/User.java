package top.xihale.repair.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;
import top.xihale.repair.enums.RoleEnum;

@Data
@Table("sys_user")
@lombok.NoArgsConstructor
@lombok.AllArgsConstructor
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
        this.account = account;
        this.hashedPassword = hashedPassword;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.building = building;
        this.room = room;
    }
}