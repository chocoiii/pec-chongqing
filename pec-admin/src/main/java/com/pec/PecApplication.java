package com.pec;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import java.net.Inet4Address;
import java.net.UnknownHostException;

/**
 * 启动程序
 * 
 * @author pec
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class },scanBasePackages = {"com.pec"})
@MapperScan(basePackages = {"com.pec.**.mapper"})
public class PecApplication
{
    public static void main(String[] args) throws UnknownHostException
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(PecApplication.class, args);
        System.out.println("(????)??  综合能源管理系统启动成功   ?(??`?)?  \n");
    }
}