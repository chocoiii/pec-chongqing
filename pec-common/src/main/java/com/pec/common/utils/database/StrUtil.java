package com.pec.common.utils.database;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

public class StrUtil {
	/**
	 * object 转换成 str
	 * 
	 * @param obj
	 * @return
	 */
	public static String ObjToStr(Object obj) {
		return obj == null ? "" : obj.toString();
	}

	/**
	 * object 转换成 int
	 * 
	 * @param obj
	 * @return
	 */
	public static int ObjToInt(Object obj) {
		if (obj != null) {
			return Integer.parseInt(StrUtil.ObjToStr(obj));
		} else {
			return 0;
		}
	}

	/**
	 * object 转换成 double
	 * 
	 * @param obj
	 * @return
	 */
	public static double ObjToDouble(Object obj) {
		return Double.parseDouble(delNullToZero(obj.toString()));
	}

	/**
	 * 处理空字符串
	 * 
	 * @param str
	 * @return
	 */
	public static String delNull(Object obj) {
		if (obj == null || "".equals(obj.toString())
				|| "null".equals(obj.toString())) {
			return "";
		}
		return obj.toString();
	}

	/**
	 * 处理空字符串,转换为0
	 * 
	 * @param str
	 * @return
	 */
	public static String delNullToZero(String str) {
		if (str == null || "".equals(str) || "null".equals(str)) {
			return "0";
		}
		return str;
	}

	/**
	 * 判空
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isEmpty(String str) {
		if (str == null || "".equals(str) || "null".equals(str)) {
			return true;
		}
		return false;
	}

	/**
	 * object对象转换成 BigDecimal
	 * 
	 * @param object
	 * @return
	 */
	public static BigDecimal toBigDecimal(Object object) {
		if (object == null || "".equals(object)) {
			return BigDecimal.ZERO;
		} else {
			return new BigDecimal(object.toString());
		}
	}

	/**
	 * string对象转换成 大写
	 * 
	 * @param String
	 * @return String
	 */
	public static String toUpperCase(String str) {
		if (!str.isEmpty()) {
			return str.toUpperCase();
		} else {
			return "";
		}
	}

	/**
	 * string对象转换成 小写
	 * 
	 * @param String
	 * @return String
	 */
	public static String toLowerCase(String str) {
		if (!str.isEmpty()) {
			return str.toLowerCase();
		} else {
			return "";
		}
	}

	/**
	 * 解码
	 * 
	 * @param value
	 * @return
	 */
	public static String decode(String value) {
		String res = "";
		try {
			res = URLDecoder.decode(value, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return res;
	}

	/**
	 * @param 返回java
	 *            .sql.Date格式的
	 * */
	public static java.sql.Date strToDate(String strDate) {
		String str = strDate;
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		java.util.Date d = null;
		try {
			d = format.parse(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		java.sql.Date date = new java.sql.Date(d.getTime());
		return date;
	}

	/**
	 * @param 返回java
	 *            .sql.Date格式的
	 * */
	public static Timestamp strToTimeStamp(String strDate) {
		String str = strDate;
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		java.util.Date d = null;
		try {
			d = format.parse(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Timestamp date = new Timestamp(d.getTime());
		return date;
	}

	/**
	 * @param 返回java
	 *            .sql.Time格式的
	 * */
	public static java.sql.Time strToTime(String strDate) {
		String str = strDate;
		SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
		java.util.Date d = null;
		try {
			d = format.parse(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		java.sql.Time time = new java.sql.Time(d.getTime());
		return time;
	}
}
