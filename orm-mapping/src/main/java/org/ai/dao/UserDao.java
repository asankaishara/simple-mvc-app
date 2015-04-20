package org.ai.dao;

import org.ai.dao.impl.UniversalDaoImpl;
import org.ai.model.User;
import java.util.List;

/**
 * Created by ishara on 3/3/2015.
 */
public abstract class UserDao extends UniversalDaoImpl {
    public abstract List<User> findAllUsers();
    public abstract User findUserById(Long id);
}
