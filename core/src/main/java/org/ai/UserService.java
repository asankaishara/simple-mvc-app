package org.ai;

/**
 * Created by ishara on 17/4/2015.
 */
import org.ai.model.User;

import java.util.List;

public interface UserService {
    User save(User user);
    User update(User user);
    void delete(User user);
    List<User> findAllUsers();
    User findUserById(Long id);
}
