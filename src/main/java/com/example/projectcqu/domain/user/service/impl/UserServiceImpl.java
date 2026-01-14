package com.example.projectcqu.domain.user.service.impl;

import com.example.projectcqu.domain.user.User;
import com.example.projectcqu.domain.user.mapper.UserMapper;
import com.example.projectcqu.domain.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        if (isUsernameExists(user.getUsername())) {
            return false; // 用户名已存在，注册失败
        }

        // 验证角色值是否有效
        if (user.getRole() == null || (user.getRole() != UserService.ROLE_USER && user.getRole() != UserService.ROLE_COURIER)) {
            // 如果角色未设置或无效，默认为普通用户
            user.setRole(UserService.ROLE_USER);
        }

        // 执行插入操作
        int result = userMapper.insert(user);
        return result > 0;
    }

    @Override
    public User login(String username, String password) {
        // 根据用户名查询用户
        User user = userMapper.findByUsername(username);

        // 检查用户是否存在且密码匹配
        if (user != null && user.getPassword().equals(password)) {
            return user; // 登录成功
        }

        return null; // 登录失败
    }

    @Override
    public boolean isUsernameExists(String username) {
        User user = userMapper.findByUsername(username);
        return user != null;
    }

    @Override
    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public java.util.List<User> getAllUsers() {
        return userMapper.findAll();
    }
}
