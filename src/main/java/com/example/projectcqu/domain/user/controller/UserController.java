package com.example.projectcqu.domain.user.controller;

import com.example.projectcqu.domain.user.User;
import com.example.projectcqu.domain.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;

/**
 * 用户控制器 - 处理登录和注册请求
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册接口
     * @param user 用户注册信息
     * @return 注册结果
     */
    @PostMapping("/register")
    public Object register(@RequestBody User user) {
        try {
            // 验证角色信息
            if (user.getRole() != null && user.getRole() != 0 && user.getRole() != 1) {
                return new Result(false, "角色值无效：0-普通用户，1-快递员", null);
            }

            boolean success = userService.register(user);
            if (success) {
                String roleText = (user.getRole() == 1) ? "快递员" : "普通用户";
                return new Result(true, "注册成功，角色为:" + roleText, null);
            } else {
                return new Result(false, "注册失败，用户名可能已存在", null);
            }
        } catch (Exception e) {
            return new Result(false, "注册过程中发生错误: " + e.getMessage(), null);
        }
    }

    /**
     * 用户登录接口
     * @param loginRequest 包含用户名和密码的登录请求
     * @return 登录结果
     */
    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest loginRequest) {
        try {
            User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            if (user != null) {
                // 登录成功，返回用户信息（不包含密码）
                User userInfo = new User();
                userInfo.setId(user.getId());
                userInfo.setUsername(user.getUsername());
                userInfo.setRealName(user.getRealName());
                userInfo.setRole(user.getRole());
                userInfo.setPhone(user.getPhone());

                String roleText = (user.getRole() == 1) ? "快递员" : "普通用户";
                return new Result(true, "登录成功，角色为:" + roleText, userInfo);
            } else {
                return new Result(false, "用户名或密码错误", null);
            }
        } catch (Exception e) {
            return new Result(false, "登录过程中发生错误: " + e.getMessage(), null);
        }
    }

    /**
     * 用户登录接口（仅限普通用户）
     * @param loginRequest 包含用户名和密码的登录请求
     * @return 登录结果
     */
    @PostMapping("/login/user")
    public Object loginUser(@RequestBody LoginRequest loginRequest) {
        try {
            User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            if (user != null && user.getRole() == 0) { // 普通用户
                // 登录成功，返回用户信息（不包含密码）
                User userInfo = new User();
                userInfo.setId(user.getId());
                userInfo.setUsername(user.getUsername());
                userInfo.setRealName(user.getRealName());
                userInfo.setRole(user.getRole());
                userInfo.setPhone(user.getPhone());

                return new Result(true, "普通用户登录成功", userInfo);
            } else if (user != null && user.getRole() != 0) {
                return new Result(false, "此接口仅限普通用户登录", null);
            } else {
                return new Result(false, "用户名或密码错误", null);
            }
        } catch (Exception e) {
            return new Result(false, "登录过程中发生错误: " + e.getMessage(), null);
        }
    }

    /**
     * 快递员登录接口（仅限快递员）
     * @param loginRequest 包含用户名和密码的登录请求
     * @return 登录结果
     */
    @PostMapping("/login/courier")
    public Object loginCourier(@RequestBody LoginRequest loginRequest) {
        try {
            User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
            if (user != null && user.getRole() == 1) { // 快递员
                // 登录成功，返回用户信息（不包含密码）
                User userInfo = new User();
                userInfo.setId(user.getId());
                userInfo.setUsername(user.getUsername());
                userInfo.setRealName(user.getRealName());
                userInfo.setRole(user.getRole());
                userInfo.setPhone(user.getPhone());

                return new Result(true, "快递员登录成功", userInfo);
            } else if (user != null && user.getRole() != 1) {
                return new Result(false, "此接口仅限快递员登录", null);
            } else {
                return new Result(false, "用户名或密码错误", null);
            }
        } catch (Exception e) {
            return new Result(false, "登录过程中发生错误: " + e.getMessage(), null);
        }
    }

    /**
     * 登录请求类
     */
    public static class LoginRequest {
        private String username;
        private String password;

        // Getter 和 Setter
        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    /**
     * 通用返回结果类
     */
    public static class Result {
        private boolean success;
        private String message;
        private Object data;

        public Result(boolean success, String message, Object data) {
            this.success = success;
            this.message = message;
            this.data = data;
        }

        // Getter 和 Setter
        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Object getData() {
            return data;
        }

        public void setData(Object data) {
            this.data = data;
        }
    }

    /**
     * 根据ID查询用户信息接口
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public Object getUserInfo(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            if (user != null) {
                // 返回用户信息（不包含密码）
                User userInfo = new User();
                userInfo.setId(user.getId());
                userInfo.setUsername(user.getUsername());
                userInfo.setRealName(user.getRealName());
                userInfo.setRole(user.getRole());
                userInfo.setPhone(user.getPhone());
                userInfo.setCreateTime(user.getCreateTime());
                userInfo.setUpdateTime(user.getUpdateTime());

                return new Result(true, "查询成功", userInfo);
            } else {
                return new Result(false, "用户不存在", null);
            }
        } catch (Exception e) {
            return new Result(false, "查询过程中发生错误: " + e.getMessage(), null);
        }
    }

    /**
     * 获取所有用户信息接口
     * @return 用户列表
     */
    @GetMapping("/list")
    public Object getAllUsers() {
        try {
            java.util.List<User> users = userService.getAllUsers();
            if (users != null && !users.isEmpty()) {
                // 创建不包含密码的用户信息列表
                java.util.List<User> userList = new java.util.ArrayList<>();
                for (User user : users) {
                    User userInfo = new User();
                    userInfo.setId(user.getId());
                    userInfo.setUsername(user.getUsername());
                    userInfo.setRealName(user.getRealName());
                    userInfo.setRole(user.getRole());
                    userInfo.setPhone(user.getPhone());
                    userInfo.setCreateTime(user.getCreateTime());
                    userInfo.setUpdateTime(user.getUpdateTime());
                    userList.add(userInfo);
                }
                return new Result(true, "查询成功", userList);
            } else {
                return new Result(true, "暂无用户数据", java.util.Collections.emptyList());
            }
        } catch (Exception e) {
            return new Result(false, "查询过程中发生错误: " + e.getMessage(), null);
        }
    }
}
