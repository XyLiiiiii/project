package com.example.projectcqu.domain.user.mapper;

import com.example.projectcqu.domain.user.User;
import org.apache.ibatis.annotations.*;

/**
 * 用户数据访问层
 */
@Mapper
public interface UserMapper {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户对象
     */
    @Select("SELECT * FROM sys_user WHERE username = #{username} AND is_deleted = 0")
    User findByUsername(@Param("username") String username);

    /**
     * 插入新用户
     * @param user 用户对象
     * @return 影响行数
     */
    @Insert("INSERT INTO sys_user (username, password, real_name, role, phone) VALUES (#{username}, #{password}, #{realName}, #{role}, #{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    /**
     * 更新用户信息
     * @param user 用户对象
     * @return 影响行数
     */
    @Update("UPDATE sys_user SET password=#{password}, real_name=#{realName}, role=#{role}, phone=#{phone}, update_time=CURRENT_TIMESTAMP WHERE id=#{id}")
    int update(User user);

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    @Select("SELECT * FROM sys_user WHERE id = #{id} AND is_deleted = 0")
    User findById(@Param("id") Long id);

    /**
     * 查询所有非删除用户
     * @return 用户列表
     */
    @Select("SELECT * FROM sys_user WHERE is_deleted = 0")
    java.util.List<User> findAll();
}
