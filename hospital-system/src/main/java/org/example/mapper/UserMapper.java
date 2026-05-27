package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.hospital.entity.User;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据 userId 查询用户
     * 对应 XML 中的 selectById
     */
    User getUserById(String userId);

    /**
     * 查询所有用户
     * 对应 XML 中的 selectList
     */
    List<User> getAllUsers();

    /**
     * ✅ 以下方法 BaseMapper 已提供，无需再写
     *
     * insert(User user)
     * deleteById(Serializable id)
     */
}