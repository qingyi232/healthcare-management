package org.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.hospital.entity.Admin;
import org.apache.ibatis.annotations.Mapper;

/**
 * Admin 持久层接口
 * 继承 BaseMapper 后，自动拥有 CRUD 能力
 */
@Mapper // 标记为 MyBatis 的 Mapper 接口
public interface AdminMapper extends BaseMapper<Admin> {
    // 这里不需要写任何代码，BaseMapper 已经提供了 insert, select, update, delete 等方法
}