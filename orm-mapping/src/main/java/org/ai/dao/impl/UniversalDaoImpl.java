package org.ai.dao.impl;

import javax.annotation.Resource;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
/**
 * Created by ishara on 3/3/2015.
 */
public abstract class UniversalDaoImpl {
    @Resource(name="sessionFactory")
    protected SessionFactory sessionFactory;

    public Object save(Object object) {
        Session session = sessionFactory.getCurrentSession();
        session.save(object);
        return object;
    }

    public Object update(Object object) {
        Session session = sessionFactory.getCurrentSession();
        session.update(object);
        return object;
    }

    public void delete(Object object) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(object);
    }
}
