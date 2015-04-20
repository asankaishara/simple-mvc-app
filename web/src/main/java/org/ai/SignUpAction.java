package org.ai;

import com.opensymphony.xwork2.ModelDriven;
import org.ai.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by ishara on 20/4/2015.
 */
public class SignUpAction implements ModelDriven {
    @Autowired
    private UserService userService;

    User user = new User();
    List<User> userList = new ArrayList<User>();

    public String execute(){
        /*you may replace the system.out by logger*/
        System.out.println("signUp action executed");
        userList.addAll(userService.findAllUsers());
        return "success";
    }

    public String addUser(){
        System.out.println("Add new user:" + user.getUserName());
        user = userService.save(user);
        System.out.println("user:" + user.getUserName() + " saved.userId:" + user.getId());
        userList.addAll(userService.findAllUsers());
        return "success";
    }

    @Override
    public Object getModel() {
        return user;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public List<User> getUserList() {
        return userList;
    }
    public void setUserList(List<User> userList) {
        this.userList = userList;
    }
}
