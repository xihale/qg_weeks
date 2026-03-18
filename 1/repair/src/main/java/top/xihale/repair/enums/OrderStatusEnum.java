package top.xihale.repair.enums;

import com.mybatisflex.annotation.EnumValue;
import top.xihale.repair.exception.GeneralException;

public enum OrderStatusEnum {

    PENDING(0, "待处理"),
    PROCESSING(1, "处理中"),
    COMPLETED(2, "已完成"),
    CANCELLED(3, "已取消");

    @EnumValue
    private final Integer code;
    private final String desc;

    OrderStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    // 同样可以写一个 fromCode 方法，方便查询和转换
    public static OrderStatusEnum fromCode(Integer code) {
        for (OrderStatusEnum status : OrderStatusEnum.values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new GeneralException("Unknown OrderStatusEnum code:" + code);
    }
}