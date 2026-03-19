现代的连接数据库的库都会提供面向对象的数据库直接操作，而不是手写 SQL 语法；这样更方便、安全，而且还可以提供编译时类型检查。

## mybatis-flex

### 定义数据表

```java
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
```

之后的程序直接引入这个表和自动生成的代码就可以很方便地操作

### Mapper

`BaseMapper` 已经包含了大多数基本的 CURD 操作逻辑了。

```java
public interface UserMapper extends BaseMapper<User> {}
```

## Service 中使用

```java
UserMapper userMapper = MybatisFlexBootstrap.getInstance().getMapper(UserMapper.class);
```

想要动态生成 `table.UserTableDef.USER` 达到 编译时 类型检查需要引入 `mybatis-flex-processor` 然后 `mybatis-flex` 会根据 `entity` 来生成 `TableDef`（可能需要 `mvn clean compile`）

动态生成了这些工具 class 之后就可以很方便且安全地进行数据库操作

```java
orderMapper.selectListByQuery(  
    QueryWrapper.create().select().from(REPAIR_ORDER)  
	    .where(REPAIR_ORDER.STUDENT_ACCOUNT.eq(studentAccount))  
        .orderBy(REPAIR_ORDER.CREATE_TIME.desc())  
);
```

## 独立初始化

如果不引入 SpringBoot 并让其帮我们做这些初始化工作的话，就需要手动初始化，可以放在 utils 内，和 mapper 相关的工具函数放在一起。

```java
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
}
```

