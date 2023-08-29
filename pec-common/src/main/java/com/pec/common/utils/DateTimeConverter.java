package com.pec.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @ClassName DateTimeConverter
 * @Description 将页面传输的日期字符串自动映射到实体类LocalDataTime属性
 * @Author chl
 * @Date 2020/11/11 17:03
 */
@Slf4j
public class DateTimeConverter implements Converter<String, LocalDateTime> {
    @Override
    public LocalDateTime convert(String s) {
        if (StringUtils.isBlank(s)) {
            return null;
        }
        try {
            LocalDate parse = LocalDate.parse(s, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            return parse.atStartOfDay();
        } catch (RuntimeException e) {
            //log.error("参数转换Date异常：" + e.getMessage());
        }
        try {
            return LocalDateTime.parse(s, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } catch (RuntimeException e) {
            //log.error("参数转换DateTime异常" + e.getMessage());
            throw new RuntimeException("在Controller转换日期格式时发生错误");
        }
    }
}
