package com.pec.common.utils;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLDecoder;

public class StrUtil {
	/**
	 * object 转换成 str
	 * @param obj
	 * @return
	 */
	public static String ObjToStr(Object obj) {
		return obj == null ? "" : obj.toString();
	}
	
	/**
	 * object 转换成 int
	 * @param obj
	 * @return
	 */
	public static int ObjToInt(Object obj) {
		if (obj != null && obj != "") {
			return Integer.parseInt(StrUtil.ObjToStr(obj));
		} else {
			return 0;
		}
	}
	
	/**
	 * object 转换成 double
	 * @param obj
	 * @return
	 */
	public static double ObjToDouble(Object obj) {
		return Double.parseDouble(delNullToZero(obj.toString()));
	}
	
	/**
	 * 处理空字符串
	 * @param obj
	 * @return
	 */
	public static String delNull(Object obj){
		if(obj==null || "".equals(obj.toString()) || "null".equals(obj.toString())){
			return "";
		}
		return obj.toString();
	}
	
	/**
	 * 处理空字符串,转换为0
	 * @param str
	 * @return
	 */
	public static String delNullToZero(String str){
		if(str==null || "".equals(str) || "null".equals(str)){
			return "0";
		}
		return str;
	}
	
	/**
	 * 判空
	 * @param str
	 * @return
	 */
	public static boolean isEmpty(String str) {
		if(str==null || "".equals(str) || "null".equals(str)){
			return true;
		}
		return false;
	}
	
	/**
	 * object对象转换成 BigDecimal
	 * @param object
	 * @return
	 */
	public static BigDecimal toBigDecimal(Object object) {
		if(object == null || "".equals(object)){
			return BigDecimal.ZERO;
		}else{
			return new BigDecimal(object.toString());
		}
	}
	
	/**
	 * 解码
	 * @param value
	 * @return
	 */
	public static String decode(String value){
	    String res = "" ;
		try {
			res = URLDecoder.decode(value, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return res;
	}

	/**
	 * 去除字符串中空格(可以替换大部分空白字符 : \\s* 可以匹配空格、制表符、换页符等空白字符的其中任意一个。)
	 * @param value
	 * @return String
	 */
	public static String delSpace(String value){
		return value.replaceAll("\\s*", "");
	}
}
