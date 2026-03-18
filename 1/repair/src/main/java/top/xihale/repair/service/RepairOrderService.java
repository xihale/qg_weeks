package top.xihale.repair.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.update.UpdateChain;
import top.xihale.repair.entity.RepairOrder;
import top.xihale.repair.entity.table.RepairOrderTableDef;
import top.xihale.repair.enums.OrderStatusEnum;
import top.xihale.repair.mapper.RepairOrderMapper;
import top.xihale.repair.utils.MyBatisUtil;

import java.util.List;

import static top.xihale.repair.entity.table.RepairOrderTableDef.REPAIR_ORDER;

public class RepairOrderService {
    private final RepairOrderMapper orderMapper = MyBatisUtil.getRepairOrderMapper();

    public void createOrder(String studentAccount, String deviceType, String description) {
        RepairOrder order = new RepairOrder();
        order.setStudentAccount(studentAccount);
        order.setDeviceType(deviceType);
        order.setDescription(description);
        order.setStatus(OrderStatusEnum.PENDING);
        orderMapper.insert(order);
    }

    public List<RepairOrder> getOrdersByStudent(String studentAccount) {
        return orderMapper.selectListByQuery(
                QueryWrapper.create().select().from(REPAIR_ORDER)
                        .where(REPAIR_ORDER.STUDENT_ACCOUNT.eq(studentAccount))
                        .orderBy(REPAIR_ORDER.CREATE_TIME.desc())
        );
    }

    public List<RepairOrder> getAllOrders() {
        return orderMapper.selectListByQuery(
                QueryWrapper.create().select().from(REPAIR_ORDER)
                        .orderBy(REPAIR_ORDER.CREATE_TIME.desc())
        );
    }

    public RepairOrder getOrderById(Integer id) {
        return orderMapper.selectOneById(id);
    }

    public boolean updateOrderStatus(Integer id, OrderStatusEnum newStatus) {
        return UpdateChain.of(RepairOrder.class)
                .set(REPAIR_ORDER.STATUS, newStatus)
                .where(REPAIR_ORDER.ID.eq(id))
                .update();
    }

    public void deleteOrder(Integer id) {
        orderMapper.deleteById(id);
    }

    public boolean cancelOrder(Integer id, String studentAccount) {
        return UpdateChain.of(RepairOrder.class)
                .set(REPAIR_ORDER.STATUS, OrderStatusEnum.CANCELLED)
                .where(REPAIR_ORDER.ID.eq(id))
                .and(REPAIR_ORDER.STUDENT_ACCOUNT.eq(studentAccount))
                .update();
    }
}
