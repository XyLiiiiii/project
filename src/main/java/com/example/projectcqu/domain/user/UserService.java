package com.example.projectcqu.domain.user;

/**
 * 用户服务接口
 */
public interface UserService {

    /** 角色常量 - 普通用户 */
    int ROLE_USER = 0;
    /** 角色常量 - 快递员 */
    int ROLE_COURIER = 1;

    /**
     * 用户注册
     * @param user 用户信息
     * @return 注册结果
     */
    boolean register(User user);

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录成功的用户信息，失败返回null
     */
    User login(String username, String password);

    /**
     * 检查用户名是否已存在
     * @param username 用户名
     * @return 是否存在
     */
    boolean isUsernameExists(String username);

    /**
     * 根据ID查询用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    User getUserById(Long id);

    /**
     * 获取所有用户信息
     * @return 用户列表
     */
    java.util.List<User> getAllUsers();
}
