package com.pec.common.utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;


public class NumericUtil {
	// 默认除法运算精度
    private static final int DEF_DIV_SCALE = 4;
    
	//保留2位小数
	public static String toFixed2(String num) {
		if(num.isEmpty()){
			return "";
		} else {
			DecimalFormat df = new DecimalFormat("#0.00");
			return df.format(Double.valueOf(num));
		}
    }
	
	//保留4位小数
	public static String toFixed4(String num) {
		if(num.isEmpty()){
			return "";
		} else {
			DecimalFormat df = new DecimalFormat("#0.0000");
			return df.format(Double.valueOf(num));
		}
    }
	
	//转换格式
	public static Double achieve(String num) {
		if(StrUtil.isEmpty(num)){
			return (double) 0;
		}else{
			return Double.valueOf(num);
		}
		
    }
	
	//去除多余的0
	public static String getPrettyNumber(String math){
		if(StrUtil.isEmpty(math)){
			return "";
		} else {
			return BigDecimal.valueOf(Double.parseDouble(math)).stripTrailingZeros().toPlainString();
		}
	}
	
	//去掉多余的0
	public static String subZeroAndDot(String s) {
		if(s.indexOf(".") > 0){
			s = s.replaceAll("0+?$", ""); //去掉多余的0
			s = s.replaceAll("[.]$", ""); //如果最后一位是.则去掉
		}
		return s;
	}
	
	
	 public static double add(final double v1, final double v2,final double v3) {
	        final BigDecimal b1 = new BigDecimal(Double.toString(v1));
	        final BigDecimal b2 = new BigDecimal(Double.toString(v2));
	        final BigDecimal b3 = new BigDecimal(Double.toString(v3));
	        return b1.add(b2).add(b3).doubleValue();
	}
	
	
	/**
     * 提供（相对）精确的除法运算，当发生除不尽的情况时，精确到 小数点以后10位，以后的数字四舍五入。
     * 
     * @param v1
     *            被除数
     * @param v2
     *            除数
     * @return double
     * @author: lovem
     * @修改记录： ==============================================================<br>
     *        日期:2018-06-17 lovem 创建方法，并实现其功能
     *        ==============================================================<br>
     */
    public static double divide(final double v1, final double v2) {
        return NumericUtil.divide(v1, v2, NumericUtil.DEF_DIV_SCALE);
    }
    
    /**
     * 提供（相对）精确的除法运算。当发生除不尽的情况时，由scale参数指 定精度，以后的数字四舍五入。
     * 
     * @param v1
     *            被除数
     * @param v2
     *            除数
     * @param scale
     *            表示表示需要精确到小数点以后几位。
     * @return double 两个参数的商
     * @author: lovem
     * @修改记录： ==============================================================<br>
     *        日期:2018-06-17 lovem 创建方法，并实现其功能
     *        ==============================================================<br>
     */
    public static double divide(final double v1, final double v2, final int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        final BigDecimal b1 = new BigDecimal(Double.toString(v1));
        final BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return b1.divide(b2, scale, BigDecimal.ROUND_HALF_UP).doubleValue();
    }
    
    /*public static void main(String[] args) {
    	System.out.println(divide(1000,33));
	}*/
}
