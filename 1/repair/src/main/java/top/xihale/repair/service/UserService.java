package top.xihale.repair.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.update.UpdateChain;
import top.xihale.repair.entity.User;
import top.xihale.repair.entity.table.UserTableDef;
import top.xihale.repair.enums.RoleEnum;
import top.xihale.repair.exception.GeneralException;
import top.xihale.repair.mapper.UserMapper;
import top.xihale.repair.utils.MyBatisUtil;
import top.xihale.repair.utils.PasswordUtil;

import static top.xihale.repair.entity.table.UserTableDef.USER;

// 增删改查

public final class UserService {
    private final UserMapper userMapper = MyBatisUtil.getUserMapper();

    public User login(String account, String password) {
        User user = userMapper.selectOneByQuery(
                QueryWrapper.create(USER.ACCOUNT.eq(account))
        );
        if(user == null || !PasswordUtil.check(password, user.getHashedPassword())) {
            throw new GeneralException("账号或密码错误");
        }
        return user;
    }

    public boolean isAccountExists(String account) {
        return userMapper.selectCountByQuery(QueryWrapper.create(UserTableDef.USER.ACCOUNT.eq(account))) > 0;
    }

    public void register(String account, String password, String phoneNumber, RoleEnum role, String building, String room) {
        if(isAccountExists(account)) {
            throw new GeneralException("账号已存在");
        }
        userMapper.insert(new User(account, PasswordUtil.hash(password),  phoneNumber, role, building, room));
    }

    public boolean updateUserInfo(Integer userId, String phone, String building, String room) {
        return UpdateChain.of(User.class)
                .set(USER.PHONE_NUMBER, phone, phone != null && !phone.isBlank())
                .set(USER.BUILDING, building, building != null && !building.isBlank())
                .set(USER.ROOM, room, room != null && !room.isBlank())
                .where(USER.ID.eq(userId))
                .update();
    }

    public boolean changePassword(Integer userId, String oldPwd, String newPwd) {
        User user = userMapper.selectOneById(userId);
        if (user == null || !PasswordUtil.check(oldPwd, user.getHashedPassword())) {
            throw new GeneralException("原密码错误");
        }

        return UpdateChain.of(User.class)
                .set(USER.HASHED_PASSWORD, PasswordUtil.hash(newPwd))
                .where(USER.ID.eq(userId))
                .update();
    }

    public void deleteUser(Integer userId) {
        userMapper.deleteById(userId);
    }

}
