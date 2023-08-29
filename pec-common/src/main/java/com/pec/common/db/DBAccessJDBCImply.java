package com.pec.common.db;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DBAccessJDBCImply implements IDBAccess {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public <T> List<T> executeSqlQuery(String sql) {
        return executeSqlQuery(sql,null);
    }

    @Override
    public <T> List<T> executeSqlQuery(String sql, Object[] params) {
        List list = jdbcTemplate.queryForList(sql,params);
        return list;
    }

    @Override
    public <T> List<T> executeSqlQuery(String sql, int pageNO, int countPerPage) {
        return executeSqlQuery(sql,null,pageNO,countPerPage);
    }

    @Override
    public <T> List<T> executeSqlQuery(String sql, int pageFrom, int pageTo, int countPerPage) {
        return executeSqlQuery(sql,null,pageFrom,pageTo,countPerPage);
    }

    @Override
    public <T> List<T> executeSqlQuery(String sql, Object[] params, int pageNO, int countPerPage) {
        if(isSelectSQL(sql)){
            throw new RuntimeException("本接口入参非Select SQL");
        }
        if ((pageNO < 1) || (countPerPage < 1)) {
            throw new RuntimeException("本接口分页查询的页号或者每页的个数不正确！");
        }

        StringBuffer sql1 = new StringBuffer();
        sql1.append(sql);
        sql1.append(" limit ?,?");
        int len = params==null?2:params.length+2;
        Object[] params1 = new Object[len];
        if(params!=null){
            for (int i = 0; i <params.length ; i++) {
                params1[i] = params[i];
            }
        }

        params1[len-2] = (pageNO-1) * countPerPage;
        params1[len-1] = pageNO * countPerPage;

        List list = jdbcTemplate.queryForList(sql1.toString(),params1);
        return list;
    }

    @Override
    public <T> List<T> executeSqlQuery(String sql, Object[] params, int pageFrom, int pageTo, int countPerPage) {
        if(isSelectSQL(sql)){
            throw new RuntimeException("本接口入参非Select SQL");
        }
        if ((pageFrom < 1) ||(pageTo < 1) || (countPerPage < 1)) {
            throw new RuntimeException("本接口分页查询的页号或者每页的个数不正确！");
        }
        StringBuffer sql1 = new StringBuffer();
        sql1.append(sql);
        sql1.append(" limit ?,?");
        int len = params.length+2;
        Object[] params1 = new Object[len];
        for (int i = 0; i <params.length ; i++) {
            params1[i] = params[i];
        }
        params[len-2] = (pageFrom-1) * countPerPage;
        params[len-1] = pageTo*countPerPage;
        List list = jdbcTemplate.queryForList(sql1.toString(),params1);
        return list;
    }

    @Override
    public Integer queryForIntWithSql(String sql) {
        return queryForIntWithSql(sql,null);
    }

    @Override
    public Integer queryForIntWithSql(String sql, Object[] params) {
        List<Map<String, Object>> mapList = jdbcTemplate.queryForList(sql, params);
        int result = 0;
        Map<String, Object> map = mapList.get(0);
        for (Object value : map.values()){
            if(value instanceof Integer){
                result = (Integer) value;
            }
        }
        return result;
    }

    @Override
    public Long queryForLongWithSql(String sql, Object[] params) {
        List<Map<String, Object>> mapList = jdbcTemplate.queryForList(sql, params);
        long result = 0L;
        Map<String, Object> map = mapList.get(0);
        for (Object value : map.values()){
            if(value instanceof Long){
                result = (Long) value;
            }
        }
        return result;
    }

    @Override
    public List queryForListWithSql(String sql) {
        return queryForListWithSql(sql, (Object[]) null);
    }

    @Override
    public List queryForListWithSql(String sql, Object[] params) {
        return jdbcTemplate.queryForList(sql,params);
    }

    @Override
    public List queryForListWithSql(String sql, RowMapper paramRowMapper) {
        return jdbcTemplate.query(sql,paramRowMapper);
    }

    @Override
    public Object queryForObjectWithSql(String sql, Object[] params, RowMapper paramRowMapper) {
        return jdbcTemplate.query(sql,params,paramRowMapper);
    }

    @Override
    public int executeSqlUpdate(String sql) {
        return executeSqlUpdate(sql,null);
    }

    @Override
    public int executeSqlUpdate(String sql, Object[] params) {
        int result = jdbcTemplate.update(sql,params);
        return result;
    }

    @Override
    public int updateWithSql(String sql) {
        return updateWithSql(sql,null);
    }

    @Override
    public int updateWithSql(String sql, Object[] params) {
        int result = jdbcTemplate.update(sql,params);
        return result;
    }

    @Override
    public Map queryForMapWithSql(String sql) {
        return queryForMapWithSql(sql,null);
    }

    @Override
    public Map queryForMapWithSql(String sql, Object[] params) {
        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, params);
        Map resMap = new HashMap();
        if(list.size()!=0){
            for (Map map:list ) {
                for (Object entry: map.entrySet() ) {
                    if(entry instanceof Map.Entry){
                        Map.Entry entry1 = (Map.Entry) entry;
                        resMap.put(entry1.getKey(),entry1.getValue());
                    }
                }
            }
        }
        return resMap;
    }

    @Override
    public long batchUpdate(String sql, List<Map<Integer, Object>> paramList) {
        List<Object[]> params = new ArrayList<Object[]>();
        for (Map<Integer, Object> map : paramList ){
            Object[] args = new Object[map.size()];
            for(Map.Entry<Integer, Object> entry : map.entrySet()){
                args[entry.getKey()] = entry.getValue();
            }
            params.add(args);
        }
        int[] number = jdbcTemplate.batchUpdate(sql,params);
        return number.length;
    }

    private boolean isSelectSQL(String sql)
    {
        if(sql.toLowerCase().trim().startsWith("select")){
            return false;
        }else {
            return true;
        }
    }

}
