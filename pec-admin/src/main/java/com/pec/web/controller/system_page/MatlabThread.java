package com.pec.web.controller.system_page;

import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.json.common.CommonController;
import com.pec.common.utils.ExceptionUtil;
import com.pec.web.matlab.CallMatlab;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;


public class MatlabThread implements Runnable{

    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    private DBAccessJDBCImply db;

    private final static String matlab_path = "E:\\pec\\matlab\\LVTF-1-timeseries";

    private final static String batFilePath = "E:\\pec\\matlab\\LVTF-1-timeseries\\call_matlab.bat";

    private static final String base_path = System.getProperty("user.dir");

    private final static int WAIT = 1000 * 60 * 7;

    //初始化状态，未开始仿真
    public final static int INIT = 0;
    //正在仿真，仿真还未结束
    public final static int BEGINNING = 1;
    //仿真完成
    public final static int FINISH = 2;
    //仿真失败
    public final static int FAIL = 3;

    public String task_id;
    public String simulate_network;
    public String electrical_distance;

    public void setDb(DBAccessJDBCImply db){
        this.db = db;
    }

    @Override
    public void run() {
        db.executeSqlUpdate(String.format("update fuse set status=%d where task_id='%s'", BEGINNING, task_id));
        try {
            CallMatlab.startSession(batFilePath, WAIT, simulate_network, electrical_distance);
            db.executeSqlUpdate(String.format("update fuse set status=%d where task_id='%s'", FINISH, task_id));
            String task_path = base_path + File.separator + "com/pec/web/matlab" + File.separator + task_id;
            File dir = new File(task_path);
            if(!dir.exists()){
                dir.mkdir();
            }
            String csv_path = matlab_path + File.separator + "network_" + simulate_network + File.separator + "sim";
            File powers_start = new File(csv_path, "ODSS_MATB_LVTF_N1_EXP_POWERS.CSV");
            File profile_start = new File(csv_path, "ODSS_MATB_LVTF_N1_EXP_Profile.CSV");
            File voltages_start = new File(csv_path, "ODSS_MATB_LVTF_N1_EXP_VOLTAGES.CSV");
            File powers_end = new File(task_path, "ODSS_MATB_LVTF_N1_EXP_POWERS.CSV");
            File profile_end = new File(task_path, "ODSS_MATB_LVTF_N1_EXP_Profile.CSV");
            File voltages_end = new File(task_path, "ODSS_MATB_LVTF_N1_EXP_VOLTAGES.CSV");
            move_file(powers_start, powers_end);
            move_file(profile_start, profile_end);
            move_file(voltages_start, voltages_end);
        }catch (Exception e){
            log.error(ExceptionUtil.getExceptionMessage(e));
            db.executeSqlUpdate(String.format("update fuse set status=%d where task_id='%s'", FAIL, task_id));
        }
    }

    public boolean move_file(File start_file, File end_file) throws IOException {
        if (start_file.renameTo(end_file)){
            return true;
        }
        else {
            throw new IOException();
        }
    }
}
