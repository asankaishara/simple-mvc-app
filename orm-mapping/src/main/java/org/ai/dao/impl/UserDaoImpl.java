package org.ai.dao.impl;

import org.ai.dao.UserDao;
import org.ai.model.User;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Created by ishara on 3/3/2015.
 */
@Repository("userDao")
public class UserDaoImpl extends UserDao{
    @Override
    public List<User> findAllUsers() {
        Session session = sessionFactory.getCurrentSession();
        List<User> result = session.createCriteria(User.class).list();
        return result;
    }

    @Override
    public User findUserById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        User result = (User)session.createCriteria(User.class)
                .add(Restrictions.eq("id", id))
                .uniqueResult();
        return result;
    }
}
