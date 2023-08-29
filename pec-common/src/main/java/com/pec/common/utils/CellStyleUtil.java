package com.pec.common.utils;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.BorderStyle;

public class CellStyleUtil {

	/**
	 * 表格主要内容标题的样式
	 * 
	 * @param wb
	 * @return
	 */
	public HSSFCellStyle getHeadCellStyle(HSSFWorkbook wb) {
		HSSFCellStyle headStyle = getBodyCellStyle(wb);
		HSSFFont font = wb.createFont();
		// font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);// 粗体显示
		headStyle.setFont(font);
		headStyle.setWrapText(true);// 自动换行
		return headStyle;
	}
	/**
	 * 表格主体内容的样式
	 * 
	 * @param wb
	 * @return
	 */
	public HSSFCellStyle getBodyCellStyle(HSSFWorkbook wb) {
		HSSFCellStyle bodyStyle = wb.createCellStyle();
		// bodyStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		// bodyStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		return bodyStyle;
	
}
	/**
	 * 设置Excel的边框
	 * 
	 * @param headStyle
	 */
	public void setBorder(HSSFCellStyle headStyle) {
//		headStyle.setBorderBottom(BorderStyle.THIN);// 底部边框线样式(细实线)
//		headStyle.setBorderLeft(BorderStyle.THIN);// 左边框线样式(细实线)
//		headStyle.setBorderRight(BorderStyle.THIN);// 右边框线样式(细实线)
//		headStyle.setBorderTop(BorderStyle.THIN);// 顶部边框线样式(细实线)
	}
}
