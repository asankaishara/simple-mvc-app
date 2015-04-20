package org.ai.impl;

import org.ai.UserService;
import org.ai.dao.UserDao;
import org.ai.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created by ishara on 17/4/2015.
 */
@Transactional
@Service("userService")
public class UserServiceImpl implements UserService{
    @Autowired
    private UserDao userDao;

    @Override
    public User save(User user) {
        return  (User) userDao.save(user);
    }

    @Override
    public User update(User user) {
        return (User) userDao.update(user);
    }

    @Override
    public void delete(User user) {
        userDao.delete(user);
    }

    @Override
    public List<User> findAllUsers() {
        return userDao.findAllUsers();
    }

    @Override
    public User findUserById(Long id) {
        return userDao.findUserById(id);
    }
}
