package com.pec.web.matlab;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CallMatlab {

    /**
     * 函数功能：调用批处理文件，启动Matlab函数
     * 与Matlab有关的命令在bat文件中描述
     * 注意：控制台调用只能启动Matlab，无法获取Matlab结束信号，因而通过计时器等待程序结束
     * @param batFilePath bat文件所在的目录，即Matlab工作目录
     * @param wait 等待Matlab运行结束的时间
     * @param arg1Network 第一个参数，网络类型
     * @param arg2distance 第二个参数，电气距离
     */
    public static void startSession(String batFilePath, int wait, String arg1Network, String arg2distance) throws Exception {
        // 步骤1：构造参数
        List<String> cmdLineList = new ArrayList<String>();
        cmdLineList.add("cmd"); // 调用控制台命令行执行程序
        cmdLineList.add("/c"); // 运行结束后关闭控制台
        cmdLineList.add("start"); // 指定bat脚本的命令
        cmdLineList.add(batFilePath); // bat文件所在路径，路径中不要有空格
        cmdLineList.add(arg1Network); //第1个参数
        cmdLineList.add(arg2distance); //第2个参数
        String[] cmdLine = cmdLineList.toArray(new String[cmdLineList.size()]);
        Runtime runtime = Runtime.getRuntime();
        // 步骤2：创建运行时环境进程
        Process process = null;
        try {
            process = runtime.exec(cmdLine); // Matlab将启动单独的进程
        } catch (IOException e) {
            System.err.println("调用控制台程序出错。");
            e.printStackTrace();
            throw new Exception();
        }
        // 步骤3：等待进程执行结束
        // 注意：由于Matlab是一个独立进程，控制台调用只能启动Matlab，无法获取Matlab结束信号
        try {
            Thread.sleep(wait);
        } catch (InterruptedException e) {
            System.err.println("等待控制台出错。");
            e.printStackTrace();
            throw new Exception();
        }
    }

    public static void main(String[] args) throws Exception {
        String batFilePath = "E:\\pec\\matlab\\LVTF-1-timeseries\\call_matlab.bat";
        int wait = 1000 * 60 * 3;
        String arg1 = "2";
        String arg2 = "0.1";
        CallMatlab.startSession(batFilePath, wait, arg1, arg2);
    }

}
