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

public class UserService {
    private final UserMapper userMapper = MyBatisUtil.getUserMapper();

    public User login(String account, String password) {
        QueryWrapper query = QueryWrapper.create()
                .where(USER.ACCOUNT.eq(account));
        User user = userMapper.selectOneByQuery(query);
        if(user == null || !PasswordUtil.check(password, user.getHashedPassword())) {
            throw new GeneralException("账号或密码错误");
        }
        return user;
    }

    public boolean isAccountExists(String account) {
        QueryWrapper query = QueryWrapper.create()
                .where(USER.ACCOUNT.eq(account));
        return userMapper.selectCountByQuery(query) > 0;
    }

    public void register(String account, String password, String phoneNumber, RoleEnum role, String building, String room) {
        if(isAccountExists(account)) {
            throw new GeneralException("账号已存在");
        }
        
        // 校验账号格式
        String accountRegex = role == RoleEnum.STUDENT ? "^(3125|3225)\\d{6}$" : "^0025\\d{6}$";
        if (!account.matches(accountRegex)) {
            throw new GeneralException("账号格式错误");
        }
        
        // 校验手机号格式
        if (phoneNumber != null && !phoneNumber.matches("^1[3-9]\\d{9}$")) {
            throw new GeneralException("手机号格式错误");
        }

        // 校验楼栋和房间号 (仅学生)
        if (role == RoleEnum.STUDENT) {
            String dormRegex = "^[a-zA-Z0-9#-]{1,20}$";
            if (building == null || !building.matches(dormRegex)) {
                throw new GeneralException("楼栋格式错误");
            }
            if (room == null || !room.matches(dormRegex)) {
                throw new GeneralException("房间号格式错误");
            }
        }

        userMapper.insert(new User(account, PasswordUtil.hash(password),  phoneNumber, role, building, room));
    }

    public boolean updateUserInfo(Integer userId, String phone, String building, String room) {
        String dormRegex = "^[a-zA-Z0-9#-]{1,20}$";
        if (phone != null && !phone.isBlank() && !phone.matches("^1[3-9]\\d{9}$")) {
            throw new GeneralException("手机号格式错误");
        }
        if (building != null && !building.isBlank() && !building.matches(dormRegex)) {
            throw new GeneralException("楼栋格式错误");
        }
        if (room != null && !room.isBlank() && !room.matches(dormRegex)) {
            throw new GeneralException("房间号格式错误");
        }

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
