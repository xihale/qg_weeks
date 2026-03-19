package top.xihale.repair.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import top.xihale.repair.enums.OrderStatusEnum;

@Data
@Table("repair_order")
@NoArgsConstructor
public class RepairOrder {

    @Id(keyType = KeyType.Auto)
    private Integer id;

    private String studentAccount;
    private String deviceType;
    private String description;
    private OrderStatusEnum status;

    public RepairOrder(String studentAccount, String deviceType, String description, OrderStatusEnum status) {
        this.studentAccount = studentAccount;
        this.deviceType = deviceType;
        this.description = description;
        this.status = status;
    }

    @Column(onInsertValue = "now()") // MySQL 插入时执行
    private LocalDateTime createTime;

    @Column(onInsertValue = "now()", onUpdateValue = "now()")
    private LocalDateTime updateTime;
}
