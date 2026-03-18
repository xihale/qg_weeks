package top.xihale.repair.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;
import top.xihale.repair.enums.OrderStatusEnum;

import java.time.LocalDateTime;

@Data
@Table("repair_order")
public class RepairOrder {
    @Id(keyType = KeyType.Auto)
    private Integer id;
    private String studentAccount;
    private String deviceType;
    private String description;
    private OrderStatusEnum status;

    @Column(onInsertValue = "now()") // MySQL 插入时执行
    private LocalDateTime createTime;
    @Column(onInsertValue = "now()", onUpdateValue = "now()")
    private LocalDateTime updateTime;
}
