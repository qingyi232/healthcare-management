package org.example.common; // 这里的包名根据你的实际包结构调整

import lombok.Data;

@Data
public class Result<T> {
    private int code; // 状态码 200=成功, 500=失败
    private String msg; // 返回信息
    private T data; // 返回的数据

    // 成功返回（不带数据）
    public static <T> Result<T> success(String msg) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        return result;
    }

    // 成功返回（带数据）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("成功");
        result.setData(data);
        return result;
    }

    // 失败返回
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }
}