package com.pec.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 将页面传输的日期字符串自动映射到实体类java.util.Date属性
 *
 * @Author jk
 */
@Slf4j
public class DateConverter implements Converter<String, Date> {
    @Override
    public Date convert(String s) {
        if (StringUtils.isBlank(s)) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (s.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            sdf = new SimpleDateFormat("yyyy-MM-dd");
        } else if (s.matches("^\\d{4}-\\d{2}$")) {
            sdf = new SimpleDateFormat("yyyy-MM");
        } else if (s.matches("^\\d{4}$")) {
            sdf = new SimpleDateFormat("yyyy");
        }
        try {
            return sdf.parse(s);
        } catch (RuntimeException | ParseException e) {
            //log.error("参数转换DateTime异常" + e.getMessage());
            throw new RuntimeException("在Controller转换日期格式时发生错误");
        }
    }
}
