package top.xihale.repair.utils;

import com.mybatisflex.core.MybatisFlexBootstrap;
import top.xihale.repair.mapper.RepairOrderMapper;
import top.xihale.repair.mapper.UserMapper;

public class MyBatisUtil {
    public static UserMapper getUserMapper() {
        return MybatisFlexBootstrap.getInstance().getMapper(UserMapper.class);
    }

    public static RepairOrderMapper getRepairOrderMapper(){
        return MybatisFlexBootstrap.getInstance().getMapper(RepairOrderMapper.class);
    }
}
