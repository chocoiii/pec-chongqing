package com.pec.common.db;

import org.springframework.jdbc.core.RowMapper;

import java.util.List;
import java.util.Map;

public interface IDBAccess {
    abstract <T> List<T> executeSqlQuery(String sql);

    abstract <T> List<T> executeSqlQuery(String sql, Object[] params);

    abstract <T> List<T> executeSqlQuery(String sql, int pageNO, int countPerPage);

    abstract <T> List<T> executeSqlQuery(String sql, int pageFrom, int pageTo, int countPerPage);

    abstract <T> List<T> executeSqlQuery(String sql, Object[] params, int pageNO, int countPerPage);

    abstract <T> List<T> executeSqlQuery(String sql, Object[] params, int pageFrom, int pageTo, int countPerPage);

    abstract Integer queryForIntWithSql(String sql);

    abstract Integer queryForIntWithSql(String sql, Object[] params);

    abstract Long queryForLongWithSql(String sql, Object[] params);

    abstract List queryForListWithSql(String sql);

    abstract List queryForListWithSql(String sql, Object[] params);

    abstract List queryForListWithSql(String sql, RowMapper paramRowMapper);

    abstract Object queryForObjectWithSql(String sql, Object[] params, RowMapper paramRowMapper);

    abstract int executeSqlUpdate(String sql);

    abstract int executeSqlUpdate(String sql, Object[] params);

    abstract int updateWithSql(String sql);

    abstract int updateWithSql(String sql, Object[] params);

    abstract Map queryForMapWithSql(String sql);

    abstract Map queryForMapWithSql(String sql, Object[] params);

    abstract long batchUpdate(String sql, List<Map<Integer, Object>> paramList);

}
