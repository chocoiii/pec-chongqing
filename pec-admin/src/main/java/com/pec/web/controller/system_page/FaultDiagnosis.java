package com.pec.web.controller.system_page;


import com.pec.common.core.domain.AjaxResult;
import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.json.common.CommonController;
import com.pec.common.utils.ExceptionUtil;
import com.pec.utils.DownloadUtils;
import com.pec.web.config.PageConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RestController
@RequestMapping("/FaultDiagnosis")
public class FaultDiagnosis {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    private static final String base_path = System.getProperty("user.dir");

    @Autowired
    private DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from fault_diagnosis");
            log.debug("[FaultDiagnosis] init successfully!");
            return AjaxResult.success("[FaultDiagnosis] init successfully!", result);
        } catch (Exception e){
            log.error("[FaultDiagnosis] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object file_name = params.get("file_name");
            String sql = String.format("select * from fault_diagnosis where file_name like '%%%s%%'", file_name);
            List result = db.executeSqlQuery(sql);
            log.debug("[FaultDiagnosis] search successfully!");
            return AjaxResult.success("[FaultDiagnosis] search successfully!", result);
        } catch (Exception e){
            log.error("[FaultDiagnosis] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/upload")
    public AjaxResult create(@RequestParam String task_id,
                             @RequestParam String file_name,
                             @RequestParam String create_time,
                             @RequestParam MultipartFile file,
                             HttpServletRequest request) {
        try {
            if(file.isEmpty()){
                log.error(String.format("[FaultDiagnosis] task_id [%s] upload failed!", task_id));
                return AjaxResult.error(String.format("[FaultDiagnosis] task_id [%s] upload failed!", task_id));
            }
            File local_file = new File(PageConfig.FaultDiagnosis_upload + task_id + ".xlsx");
            file.transferTo(local_file);
            String sql = String.format("insert into fault_diagnosis values('%s','%s','%s',%d)", task_id, file_name, create_time, PythonThread.INIT);
            db.executeSqlUpdate(sql);
            log.debug(String.format("[FaultDiagnosis] task_id [%s] create successfully!", task_id));
            return AjaxResult.success(String.format("[FaultDiagnosis] task_id [%s] create successfully!", task_id));
        } catch (Exception e) {
            log.error(String.format("[FaultDiagnosis] task_id [%s] create failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/delete")
    public AjaxResult delete(@RequestParam String task_id){
        try {
            String sql = String.format("delete from fault_diagnosis where task_id='%s'", task_id);
            db.executeSqlUpdate(sql);
            log.debug("[FaultDiagnosis] delete successfully!");
            return AjaxResult.success("[FaultDiagnosis] delete successfully!");
        } catch (Exception e){
            log.error("[FaultDiagnosis] delete failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/begin")
    public AjaxResult begin(@RequestBody Map params){
        String task_id = (String) params.get("task_id");
        try {
            List<Map> result = db.executeSqlQuery(String.format("select * from fault_diagnosis where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            log.debug(String.format("[FaultDiagnosis] task_id [%s] get status %d", task_id, status));
            if(status != 0){
                log.error(String.format("[FaultDiagnosis] task_id [%s] status is not init, can't begin!", task_id));
                return AjaxResult.error(String.format("[FaultDiagnosis] task_id [%s] status is not init, can't begin!", task_id));
            }
            PythonThread pythonThread = new PythonThread();
            pythonThread.task_id = task_id;
            pythonThread.setDb(db);
            Thread t = new Thread(pythonThread);
            t.start();
            log.debug(String.format("[FaultDiagnosis] task_id [%s] is beginning!", task_id));
            return AjaxResult.success(String.format("[FaultDiagnosis] task_id [%s] is beginning!", task_id));
        }catch (Exception e){
            log.error(String.format("[FaultDiagnosis] task_id [%s] begin failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/download")
    public ResponseEntity<FileSystemResource> download(@RequestBody Map params){
        String task_id = (String) params.get("task_id");
        try {
            String static_path = PageConfig.FaultDiagnosis_download + task_id + ".txt";
            File file = new File(static_path);
            List<Map> result = db.executeSqlQuery(String.format("select status from fault_diagnosis where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            if (!(file.exists() && status == 2)){
                log.error(String.format("[FaultDiagnosis] task_id [%s] no file to download, maybe task isn't over!", task_id));
                return null;
            }
            log.debug(String.format("[FaultDiagnosis] task_id [%s] download successfully!", task_id));
            return DownloadUtils.download(file);
        } catch (Exception e){
            log.error(String.format("[FaultDiagnosis] task_id [%s] download failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return null;
        }
    }


    @GetMapping("/status")
    public AjaxResult status(@RequestParam String task_id){
        try {
            List<Map> result = db.executeSqlQuery(String.format("select status from fault_diagnosis where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            log.debug(String.format("[FaultDiagnosis] task_id [%s] has status %d", task_id, status));
            return AjaxResult.success(String.format("[FaultDiagnosis] task_id [%s] has status %d", task_id, status), status);
        }catch (Exception e){
            log.error(String.format("[FaultDiagnosis] task_id [%s] get status failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/result")
    public AjaxResult result(@RequestParam String task_id){
        try {
            List<Map> result = db.executeSqlQuery(String.format("select status from fault_diagnosis where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            String static_path = PageConfig.FaultDiagnosis_download + task_id + ".txt";
            File file = new File(static_path);
            if(!(status == 2 && file.exists())){
                log.error(String.format("[FaultDiagnosis] task_id [%s] get result failed!", task_id));
                return AjaxResult.error(String.format("[FaultDiagnosis] task_id [%s] get result failed!", task_id));
            }
            InputStreamReader read = new InputStreamReader(new FileInputStream(file), "UTF-8");
            BufferedReader bf = new BufferedReader(read);
            String line = null;
            int id = 1;
            List<Map<String, String>> result_list = new ArrayList<>();
            while((line = bf.readLine()) != null) {
                String[] split_line = line.split(" ");
                Map<String, String> dict = new HashMap<>();
                dict.put("id", String.valueOf(id));
                dict.put("serial_number", split_line[0]);
                dict.put("date", split_line[1]);
                dict.put("is_fault", split_line[2]);
                dict.put("type", split_line[3]);
                dict.put("health", split_line[4]);
                dict.put("level", split_line[5]);
                result_list.add(dict);
                id++;
            }
            log.debug(String.format("[FaultDiagnosis] task_id [%s] get result successfully!", task_id));
            return AjaxResult.success(result_list);
        } catch (Exception e) {
            log.error(String.format("[FaultDiagnosis] task_id [%s] get result failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
