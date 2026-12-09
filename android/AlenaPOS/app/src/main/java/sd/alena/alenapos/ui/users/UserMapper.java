package sd.alena.alenapos.ui.users;

import java.util.ArrayList;
import java.util.List;

import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.users.User;

public class UserMapper {

    private UserMapper() {} // prevent instantiation

    public static User fromEntity(UsersEntity e, String userNo) {
        if (e == null) return null;

        User user = new User(
                e.userId,
                userNo,   // "no"
                e.userName
        );

        // map ONLY what you need
        user.permissions = e.Permissions;
        user.lastLogin = e.LastLogin;
        user.suspended = e.Suspended;
        user.userPass = e.userPass;


        return user;
    }
    public static List<User> mapEntities(List<UsersEntity> entities) {
        List<User> list = new ArrayList<>();
        String userNo = "";
        int no = 0;
        for (UsersEntity e : entities) {
            no = no+1;
            userNo = String.valueOf(no) + "- ";
            list.add(UserMapper.fromEntity(e, userNo));
        }

        return list;
    }
}
