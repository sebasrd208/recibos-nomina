package com.example.mybatis.config;

import java.sql.Blob;
import java.sql.ResultSet;
import java.util.HexFormat;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.BaseTypeHandler;

public class HexBlobTypeHandler extends BaseTypeHandler<String> {

    @Override
    public void setNonNullParameter(
            PreparedStatement ps,
            int i,
            String parameter,
            JdbcType jdbcType
    ) throws SQLException {
        ps.setBytes(i, HexFormat.of().parseHex(parameter));
    }

    @Override
    public String getNullableResult(
            ResultSet rs,
            String columnName
    ) throws SQLException {
        return convertirBlob(rs.getBlob(columnName));
    }

    @Override
    public String getNullableResult(
            ResultSet rs,
            int columnIndex
    ) throws SQLException {
        return convertirBlob(rs.getBlob(columnIndex));
    }

    @Override
    public String getNullableResult(
            CallableStatement cs,
            int columnIndex
    ) throws SQLException {
        return convertirBlob(cs.getBlob(columnIndex));
    }

    private String convertirBlob(Blob blob) throws SQLException {
        if (blob == null) {
            return null;
        }

        try {
            long longitud = blob.length();

            if (longitud > Integer.MAX_VALUE) {
                throw new SQLException("El BLOB excede el tamaño máximo permitido.");
            }

            byte[] datos = blob.getBytes(1, (int) longitud);
            return HexFormat.of().formatHex(datos);

        } finally {
            blob.free();
        }
    }
}
