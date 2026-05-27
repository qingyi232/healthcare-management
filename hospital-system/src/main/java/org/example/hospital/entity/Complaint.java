package org.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("complaint")
public class Complaint {

    // 对应截图中的 complaint_id
    @TableId(value = "complaint_id", type = IdType.ASSIGN_ID) // 使用雪花算法生成Long型ID，或者用 ASSIGN_UUID
    private String complaintId;

    private String userId;

    private String content;

    private Integer status; // 0:未处理, 1:已处理

    private LocalDateTime createTime;
}