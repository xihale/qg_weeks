package top.xihale.repair.utils;

import com.mybatisflex.core.MybatisFlexBootstrap;
import com.zaxxer.hikari.HikariDataSource;
import top.xihale.repair.mapper.RepairOrderMapper;
import top.xihale.repair.mapper.UserMapper;

public class MyBatisUtil {

    static {
        // 初始化 Hikari 数据源
        HikariDataSource dataSource = new HikariDataSource();
        // 修改这里的数据库连接配置为你自己的 MySQL 环境
        dataSource.setJdbcUrl("jdbc:mysql://127.0.0.1:3306/repair_db?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai");
        dataSource.setUsername("root");
        dataSource.setPassword("123456"); 
        
        // 启动 MyBatis-Flex
        MybatisFlexBootstrap.getInstance()
                .setDataSource(dataSource)
                .addMapper(UserMapper.class)
                .addMapper(RepairOrderMapper.class)
                .start();
    }

    public static UserMapper getUserMapper() {
        return MybatisFlexBootstrap.getInstance().getMapper(UserMapper.class);
    }

    public static RepairOrderMapper getRepairOrderMapper(){
        return MybatisFlexBootstrap.getInstance().getMapper(RepairOrderMapper.class);
    }
}
