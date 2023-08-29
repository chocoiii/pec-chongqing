package com.pec.web.controller.system_page;

import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.json.common.CommonController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class PythonThread implements Runnable{
    //初始化状态，未开始仿真
    public final static int INIT = 0;
    //正在仿真，仿真还未结束
    public final static int BEGINNING = 1;
    //仿真完成
    public final static int FINISH = 2;
    //仿真失败
    public final static int FAIL = 3;

    private static final String base_path = System.getProperty("user.dir");

    public String task_id;
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);
    private DBAccessJDBCImply db;

    public static String python_script = "/home/pec-Sepa/FaultWarning/charging_pile_warning_service.py";
    public static String python_exe = "/home/pec-Sepa/pec_venv/bin/python";

    public void setDb(DBAccessJDBCImply db){
        this.db = db;
    }

    @Override
    public void run(){
        Process proc;
        db.executeSqlUpdate(String.format("update fault_diagnosis set status=%d where task_id='%s'", BEGINNING, task_id));
        try {
            List<String> inputArgs = new ArrayList<>();
            inputArgs.add(PythonThread.python_exe);
            inputArgs.add(PythonThread.python_script);
            inputArgs.add(task_id);
            proc = Runtime.getRuntime().exec(inputArgs.toArray(new String[inputArgs.size()]));
            BufferedReader in = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            String line = null;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }
            in.close();
            proc.waitFor();
            db.executeSqlUpdate(String.format("update fault_diagnosis set status=%d where task_id='%s'", FINISH, task_id));
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            db.executeSqlUpdate(String.format("update fault_diagnosis set status=%d where task_id='%s'", FAIL, task_id));
        }
    }
}
