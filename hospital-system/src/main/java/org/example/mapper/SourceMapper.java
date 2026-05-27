package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.hospital.entity.Source;
import java.util.List;

@Mapper
public interface SourceMapper {

    // 根据排班ID查询号源列表
    List<Source> selectBySchedulingId(String schedulingId);

    // 锁定号源 (核心：防止超卖)
    @Update({
            "UPDATE source",
            "SET remain_num = remain_num - 1,",
            "source_status = CASE WHEN remain_num - 1 <= 0 THEN 0 ELSE 1 END ",
            "WHERE source_id = #{sourceId} AND remain_num > 0"
    })
    int updateSourceRemain(String sourceId);
    int lockSource(@Param("sourceId") String sourceId);

    // 批量插入号源 (用于NSGA-II算法生成排班后)
    int batchInsert(@Param("list") List<Source> sources);
}