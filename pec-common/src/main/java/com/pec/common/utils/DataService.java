package com.pec.common.utils;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 分页控件工具类
 */
@Component
public class DataService {
	
	protected final static Log logger = LogFactory.getLog(DataService.class);
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public static DataService dataService;
	
	@PostConstruct
	public void init(){
		dataService = this;
		dataService.jdbcTemplate = this.jdbcTemplate;
	}
	
	public static int getQueryResultSize(String selectSql) {
		StringBuffer newsql = new StringBuffer();
 		newsql.append("select count(*) from (").append(selectSql).append(") as t");
		Integer count = 0;
		try {
			count = dataService.jdbcTemplate.queryForObject(newsql.toString(), Integer.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}
	
	public static List<Map<String, String>> warpperJsons(String jsons) {

		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true);
		mapper.configure(JsonParser.Feature.ALLOW_SINGLE_QUOTES, true);
		mapper.configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true);
		List<Map<String, String>> list = new ArrayList<Map<String, String>>();
		try {
			list = mapper.readValue(jsons.toString(),
					new TypeReference<List<Map<String, String>>>() {
					});
		} catch (JsonParseException e) {
			logger.error(e.getMessage());
		} catch (JsonMappingException e) {
			logger.error(e.getMessage());
		} catch (IOException e) {
			logger.error(e.getMessage());
		}
		return list;
	}
	
	public static String getJsonResult( String [] cols, List<?> data) {
		StringBuffer result = new StringBuffer("[");

		if (cols != null && data != null) {
			int colNum = cols.length;
			int recordNum = data.size();
			for (int i = 0; i < recordNum; i++) {
				result.append("{");

				Object[] record = null;

				if (colNum == 1) {
					record = new Object[1];
					record[0] = data.get(i);
				} else {
					record = (Object[]) data.get(i);
				}
				for (int j = 0; j < colNum; j++) {
					result.append("'")
							.append(cols[j])
							.append("':'");
					Object value = record[j];
					if (value == null)
						value = "";
					if (value.toString().indexOf("\\") > -1) { // 字段值含反斜杠\
						value = value.toString().replace("\\", "\\\\");
					}
					result.append(value).append("'");
					if (j < colNum - 1) {
						result.append(",");
					}
				}

				result.append("}");

				if (i < recordNum - 1) {
					result.append(",");
				}
			}
		}
		result.append("]");
		return result.toString();
	}



	/**
	 * 获取参数
	 * count 总条数
	 * list返回的数组
	 * @return
	 */
	public static JSONObject getTableData(int count, List<Map<String,Object>> list) {
		JSONObject res = new JSONObject();
		res.put("recordsTotal",count);
		res.put("recordsFiltered",count);
		res.put("data",list);
		return res;
	}
}
