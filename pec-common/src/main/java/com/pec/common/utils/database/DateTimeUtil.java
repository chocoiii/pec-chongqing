package com.pec.common.utils.database;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 时间工具类
 * 
 */
public class DateTimeUtil {

	private static String FORMATTIME_DATE = "yyyy-MM-dd";
	private static String FORMATTIME_DATETIME = "yyyy-MM-dd HH:mm:ss";
	private static String FORMATTIME = "yyyyMMdd";
	private static String FORMATTIME_DATETIME_SEC = "yyyyMMddHHmmss";
	private static String FORMATTIME_DATE_MIN = "yyyyMMddHHmm";
	private static String FORMATTIME_DATE_HOR = "yyyy-MM-dd HH";

	/**
	 * 锁对象
	 */
	private static final Object lockObj = new Object();

	/**
	 * 存放不同的日期模板格式的sdf的Map
	 */
	private static Map<String, ThreadLocal<SimpleDateFormat>> sdfMap = new HashMap<String, ThreadLocal<SimpleDateFormat>>();

	/**
	 * 返回一个ThreadLocal的sdf,每个线程只会new一次sdf
	 * 
	 * @param pattern
	 * @return
	 */
	private static SimpleDateFormat getSdf(final String pattern) {
		ThreadLocal<SimpleDateFormat> local = sdfMap.get(pattern);

		// 此处的双重判断和同步是为了防止sdfMap这个单例被多次put重复的sdf
		if (local == null) {
			synchronized (lockObj) {
				local = sdfMap.get(pattern);
				if (null == local) {
					// 这里是关键,使用ThreadLocal<SimpleDateFormat>替代原来直接new
					// SimpleDateFormat
					local = new ThreadLocal<SimpleDateFormat>() {

						@Override
						protected SimpleDateFormat initialValue() {
							return new SimpleDateFormat(pattern);
						}
					};
					sdfMap.put(pattern, local);
				}
			}
		}

		return local.get();
	}

	public static String getDateTime(Timestamp sourceDate) {
		if (sourceDate == null) {
			return "";
		}
		return getSdf(FORMATTIME_DATETIME).format(sourceDate);
	}

	public static String getDateTime(Date sourceDate) {
		if (sourceDate == null) {
			return "";
		}
		return getSdf(FORMATTIME_DATETIME).format(sourceDate);
	}

	public static String getCurrDate(Date sourceDate) {
		if (sourceDate == null) {
			return "";
		}
		return getSdf(FORMATTIME_DATE).format(sourceDate);
	}

	public static Date getSysNowDate() {
		return new Date();
	}

	/**
	 * 取得当前时间
	 * 
	 * @return Timestamp类型
	 */
	public static Timestamp getTimestamp() {
		return new Timestamp(new Date().getTime());
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyy-MM-dd 格式
	 */
	public static String getCurrentDate() {
		return getSdf(FORMATTIME_DATE).format(new Date());
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyMMdd格式
	 */
	public static String getCurrentSequnceDate() {
		String today = null;
		today = getSdf(FORMATTIME_DATE).format(new Date());
		today = today.replace("-", "");
		today = today.substring(2, today.length());
		return today;
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyy-MM-dd HH:mm:ss 格式
	 */
	public static String getCurrentTime() {
		return getSdf(FORMATTIME_DATETIME).format(new Date());
	}

	/**
	 * 取得前一天日期
	 * 
	 * @return yyyy-MM-dd 格式
	 */
	public static String getYesterDay() {
		return getSdf(FORMATTIME_DATE).format(
				new Date(
						System.currentTimeMillis() - 1000 * 3600 * 24));
	}

	/**
	 * 取得前一天日期
	 * 
	 * @return yyyyMMdd 格式
	 */
	public static String getYesterDay2() {
		return getSdf(FORMATTIME).format(
				new Date(
						System.currentTimeMillis() - 1000 * 3600 * 24));
	}

	/**
	 * 取得前一天日期
	 * 
	 * @return yyyyMMdd格式
	 */
	public static String getYesterDayByData() {
		return getSdf(FORMATTIME).format(
				new Date(
						System.currentTimeMillis() - 1000 * 3600 * 24));
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyyMMddHHmmss 格式
	 */
	public static String getCompactTime() {
		return getSdf(FORMATTIME_DATETIME_SEC).format(new Date());
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyyMMddHHmmss 格式
	 */
	public static String getCompactTime(Date date) {
		return getSdf(FORMATTIME_DATETIME_SEC).format(date);
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyyMMddHHmm 格式
	 */
	public static String getTimeByMinute() {
		return getSdf(FORMATTIME_DATE_MIN).format(new Date());
	}

	/**
	 * 取得当前时间
	 * 
	 * @return yyyy-MM-dd HH 格式
	 */
	public static String getTimeByHour() {
		return getSdf(FORMATTIME_DATE_HOR).format(new Date());
	}

	/**
	 * 取得当前日期
	 * 
	 * @return yyyyMMdd 格式
	 */
	public static String getCompactDate() {
		return getSdf(FORMATTIME).format(new Date());
	}

	/**
	 * 取得当前日期
	 * 
	 * @return yyyyMMdd 格式
	 * @throws ParseException
	 */
	public static Date getCompactDate(String dateString) throws ParseException {
		return getSdf(FORMATTIME).parse(dateString);
	}

	/**
	 * 取得当前日期
	 * 
	 * @return yyyyMMdd 格式
	 */
	public static String getCompactDate(Date date) {
		return getSdf(FORMATTIME).format(date);
	}

	public static String getTimeInMillis() {
		Calendar cal = Calendar.getInstance();
		return Long.toString(cal.getTimeInMillis());
	}

}
