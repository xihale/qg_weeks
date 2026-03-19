package top.xihale.repair.enums;

import com.mybatisflex.annotation.EnumValue;
import lombok.Getter;
import top.xihale.repair.exception.GeneralException;

@Getter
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

  // TODO: change
  public static OrderStatusEnum fromCode(Integer code) {
    for (OrderStatusEnum status : OrderStatusEnum.values()) {
      if (status.getCode().equals(code)) {
        return status;
      }
    }
    throw new GeneralException("Unknown OrderStatusEnum code:" + code);
  }
}
