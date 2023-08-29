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
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RestController
@RequestMapping("/Inference")
public class Inference {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    private DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from inference");
            log.debug("[Inference] init successfully!");
            return AjaxResult.success("[Inference] init successfully!", result);
        } catch (Exception e){
            log.error("[Inference] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object file_name = params.get("file_name");
            String sql = String.format("select * from inference where file_name like '%%%s%%'", file_name);
            List result = db.executeSqlQuery(sql);
            log.debug("[Inference] search successfully!");
            return AjaxResult.success("[Inference] search successfully!", result);
        } catch (Exception e){
            log.error("[Inference] search failed!");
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
                log.error(String.format("[Inference] task_id [%s] upload failed!", task_id));
                return AjaxResult.error(String.format("[Inference] task_id [%s] upload failed!", task_id));
            }
            File local_file = new File(PageConfig.Inference_upload + task_id + ".xlsx");
            file.transferTo(local_file);
            String sql = String.format("insert into inference values('%s','%s','%s',%d)", task_id, file_name, create_time, PythonThread.INIT);
            db.executeSqlUpdate(sql);
            log.debug(String.format("[Inference] task_id [%s] create successfully!", task_id));
            return AjaxResult.success(String.format("[Inference] task_id [%s] create successfully!", task_id));
        } catch (Exception e) {
            log.error(String.format("[Inference] task_id [%s] create failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/delete")
    public AjaxResult delete(@RequestParam String task_id){
        try {
            String sql = String.format("delete from inference where task_id='%s'", task_id);
            db.executeSqlUpdate(sql);
            log.debug("[Inference] delete successfully!");
            return AjaxResult.success("[Inference] delete successfully!");
        } catch (Exception e){
            log.error("[Inference] delete failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }


    @PostMapping("/download")
    public ResponseEntity<FileSystemResource> download(@RequestBody Map params){
        String task_id = (String) params.get("task_id");
        try {
            String static_path = PageConfig.Inference_download + task_id + ".txt";
            File file = new File(static_path);
            List<Map> result = db.executeSqlQuery(String.format("select status from inference where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            if (!file.exists()){
                log.error(String.format("[Inference] task_id [%s] no file to download, maybe task isn't over!", task_id));
                return null;
            }
            log.debug(String.format("[Inference] task_id [%s] download successfully!", task_id));
            return DownloadUtils.download(file);
        } catch (Exception e){
            log.error(String.format("[Inference] task_id [%s] download failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return null;
        }
    }


    @GetMapping("/status")
    public AjaxResult status(@RequestParam String task_id){
        try {
            List<Map> result = db.executeSqlQuery(String.format("select status from inference where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            log.debug(String.format("[Inference] task_id [%s] has status %d", task_id, status));
            return AjaxResult.success(String.format("[Inference] task_id [%s] has status %d", task_id, status), status);
        }catch (Exception e){
            log.error(String.format("[Inference] task_id [%s] get status failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/result")
    public AjaxResult result(@RequestParam String task_id){
        try {
            List<Map> result = db.executeSqlQuery(String.format("select status from inference where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            String static_path = PageConfig.Inference_download + task_id + ".txt";
            File file = new File(static_path);
            if(!file.exists()){
                log.error(String.format("[Inference] task_id [%s] get result failed!", task_id));
                return AjaxResult.error(String.format("[Inference] task_id [%s] get result failed!", task_id));
            }
            InputStreamReader read = new InputStreamReader(new FileInputStream(file), "UTF-8");
            BufferedReader bf = new BufferedReader(read);
            String line = null;
            List<Map<String, String>> result_list = new ArrayList<>();
            while((line = bf.readLine()) != null) {
                String[] split_line = line.split(" . ");
                Map<String, String> dict = new HashMap<>();
                String[] split_left = split_line[0].split(" ");
                String[] split_right = split_line[1].split("：");
                dict.put("code", split_left[2]);
                dict.put("serial_number", split_left[4]);
                dict.put("rule", split_right[1]);
                result_list.add(dict);
            }
            log.debug(String.format("[Inference] task_id [%s] get result successfully!", task_id));
            return AjaxResult.success(result_list);
        } catch (Exception e) {
            log.error(String.format("[Inference] task_id [%s] get result failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
