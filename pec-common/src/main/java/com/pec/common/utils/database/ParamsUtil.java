package com.pec.common.utils.database;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import com.alibaba.fastjson.JSONObject;

/**
 * 参数处理方法： 1：解析前台传递参数 2：返回前端表格参数
 * 
 * @author 师登举
 * @date 2018年12月20日
 */
public class ParamsUtil {

	/**
	 * 获取参数
	 * 
	 * @param request
	 * @return
	 */
	public static Map<String, Object> getParams(HttpServletRequest request) {
		Map<String, Object> res = new HashMap<String, Object>();
		// 开始记录
		int start = request.getParameter("start") == null ? 0 : Integer
				.parseInt(request.getParameter("start"));
		// 每页长度
		int length = request.getParameter("length") == null ? 0 : Integer
				.parseInt(request.getParameter("length"));

		int code = request.getParameter("code") == null ? 0 : Integer
				.parseInt(request.getParameter("code"));
		String msg = request.getParameter("msg") == null ? "" : request
				.getParameter("msg");

		String params = request.getParameter("params");//

		// 设置 draw
		res.put("code", code);
		res.put("msg", msg);
		// 当前页
		if (length != 0) {
			int pageIndex = start / length + 1;
			res.put("pageIndex", pageIndex);
			res.put("pageSize", length);
		}
		 JSONObject myJson = JSONObject.parseObject(params);
		if (myJson != null) {
			Map<String, Object> hm = myJson;
			Set<Map.Entry<String, Object>> entrySet = hm.entrySet();
			Iterator<Map.Entry<String, Object>> iter = entrySet.iterator();
			while (iter.hasNext()) {
				Map.Entry<String, Object> entry = iter.next();
				res.put(entry.getKey(), entry.getValue());
			}
		}
		return res;
	}

	/**
	 * 获取参数 count 总条数 map 参数 list返回的数组 DicItem 返回数据字典值
	 * @param count
	 * @return
	 */
	public static JSONObject getTableData(int count, Map<String, Object> map,
			List<Map<String, Object>> list) {
		JSONObject res = new JSONObject();
		res.put("code", map.get("code") == null ? 0 : map.get("code"));
		res.put("msg", map.get("msg") == null ? "" : map.get("msg"));
		res.put("count", count);
		res.put("data", list);
		return res;
	}

	/**
	 * 返回list
	 * 
	 * @param list
	 * @return
	 */
	public static JSONObject getTableData(List<Map<String, Object>> list) {
		JSONObject res = new JSONObject();
		res.put("data", list);
		return res;
	}

	/**
	 * 返回Map
	 * 
	 * @param msgMap
	 * @return
	 */
	public static JSONObject renderJsonMap(Map<String, Object> msgMap) {
		JSONObject res = new JSONObject();
		res.put("msg", msgMap);
		return res;
	}

	/**
	 * 获取reques中的参数 Map形式返回
	 * 
	 * @param request
	 * @return
	 */
	public static Map<String, String> getparamsToMap(HttpServletRequest request) {
		Map<String, String> values = new HashMap<String, String>();
		Enumeration<String> paramNames = request.getParameterNames();
		while (paramNames.hasMoreElements()) {
			String name = (String) paramNames.nextElement();
			String value = request.getParameter(name);
			values.put(name, value);
		}
		return values;
	}

	public static Map<String, Object> getparams_objToMap(
			HttpServletRequest request) {
		Map<String, Object> values = new HashMap<String, Object>();
		Enumeration<String> paramNames = request.getParameterNames();
		while (paramNames.hasMoreElements()) {
			String name = (String) paramNames.nextElement();
			String value = request.getParameter(name);
			values.put(name, value);
		}
		return values;
	}
}
