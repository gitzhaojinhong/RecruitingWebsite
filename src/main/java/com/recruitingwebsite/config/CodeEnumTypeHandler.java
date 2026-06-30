package com.recruitingwebsite.config;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 处理 Java 枚举与数据库整数字段的映射转换
 写入时：调用枚举的 getCode() 方法获取整数值存入数据库
 读取时：将数据库的整数通过 getCode() 匹配回对应的枚举对象
 * @param <E>
 */
public class CodeEnumTypeHandler<E extends Enum<E>> extends BaseTypeHandler<E> {

    private final Class<E> type;
    private final E[] enums;

    public CodeEnumTypeHandler(Class<E> type) {
        if (type == null) {
            throw new IllegalArgumentException("Type argument cannot be null");
        }
        this.type = type;
        this.enums = type.getEnumConstants();
    }

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, E parameter, JdbcType jdbcType) throws SQLException {
        try {
            Object code = parameter.getClass().getMethod("getCode").invoke(parameter);
            ps.setInt(i, ((Number) code).intValue());
        } catch (Exception e) {
            throw new SQLException("Failed to get code from enum: " + parameter, e);
        }
    }

    @Override
    public E getNullableResult(ResultSet rs, String columnName) throws SQLException {
        int code = rs.getInt(columnName);
        return rs.wasNull() ? null : getByCode(code);
    }

    @Override
    public E getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        int code = rs.getInt(columnIndex);
        return rs.wasNull() ? null : getByCode(code);
    }

    @Override
    public E getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        int code = cs.getInt(columnIndex);
        return cs.wasNull() ? null : getByCode(code);
    }

    @SuppressWarnings("unchecked")
    private E getByCode(int code) {
        for (E e : enums) {
            try {
                Object enumCode = e.getClass().getMethod("getCode").invoke(e);
                if (((Number) enumCode).intValue() == code) {
                    return e;
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }
}
