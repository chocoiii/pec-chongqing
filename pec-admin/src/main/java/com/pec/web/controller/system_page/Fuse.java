package com.pec.web.controller.system_page;

import com.pec.common.core.domain.AjaxResult;
import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.utils.ExceptionUtil;
import com.pec.common.json.common.CommonController;
import com.pec.utils.DownloadUtils;
import com.pec.utils.ZipUtils;
import com.pec.web.config.PageConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import javax.activation.MimetypesFileTypeMap;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
@RestController
@RequestMapping("/Fuse")
public class Fuse{

    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    private static final String base_path = System.getProperty("user.dir");

    @Autowired
    private DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from fuse");
            log.debug("[Fuse] init successfully!");
            return AjaxResult.success("[Fuse] init successfully!", result);
        } catch (Exception e){
            log.error("[Fuse] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object file_name = params.get("file_name");
            String sql = String.format("select * from fuse where file_name like '%%%s%%'", file_name);
            List result = db.executeSqlQuery(sql);
            log.debug("[Fuse] search successfully!");
            return AjaxResult.success("[Fuse] search successfully!", result);
        } catch (Exception e){
            log.error("[Fuse] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/create")
    public AjaxResult create(@RequestParam String task_id,
                             @RequestParam String file_name,
                             @RequestParam Integer simulate_network,
                             @RequestParam Float electrical_distance,
                             @RequestParam String create_time) {
        try {
            String sql = String.format("insert into fuse values('%s','%s',%d,%f,'%s',%d)", task_id, file_name, simulate_network, electrical_distance, create_time, MatlabThread.INIT);
            db.executeSqlUpdate(sql);
            log.debug("[Fuse] create successfully!");
            return AjaxResult.success("[Fuse] create successfully!");
        } catch (Exception e) {
            log.error("[Fuse] create failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/delete")
    public AjaxResult delete(@RequestParam String task_id){
        try {
            String sql = String.format("delete from fuse where task_id='%s'", task_id);
            db.executeSqlUpdate(sql);
            log.debug("[Fuse] delete successfully!");
            return AjaxResult.success("[Fuse] delete successfully!");
        } catch (Exception e){
            log.error("[Fuse] delete failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/begin")
    public AjaxResult begin(@RequestBody Map params){
        String task_id = (String) params.get("task_id");
        try {
            List<Map> result = db.executeSqlQuery(String.format("select * from fuse where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            String simulate_network = String.valueOf(result.get(0).get("simulate_network"));
            String electrical_distance = String.valueOf(result.get(0).get("electrical_distance"));
            log.debug(String.format("[Fuse] task_id [%s] get status %d", task_id, status));
            if(status != 0){
                log.error(String.format("[Fuse] task_id [%s] status is not init, can't begin!", task_id));
                return AjaxResult.error(String.format("[Fuse] task_id [%s] status is not init, can't begin!", task_id));
            }
            MatlabThread fuse = new MatlabThread();
            fuse.task_id = task_id;
            fuse.simulate_network = simulate_network;
            fuse.electrical_distance = electrical_distance;
            fuse.setDb(db);
            Thread t = new Thread(fuse);
            t.start();
            log.debug(String.format("[Fuse] task_id [%s] is beginning!", task_id));
            return AjaxResult.success(String.format("[Fuse] task_id [%s] is beginning!", task_id));
        }catch (Exception e){
            log.error(String.format("[Fuse] task_id [%s] begin failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/download")
    public ResponseEntity<FileSystemResource> download(@RequestBody Map params){
        String task_id = (String) params.get("task_id");
        try {
            String static_path = PageConfig.Fuse_download + task_id;
            String zip_path = static_path + ".zip";
            File zip = new File(zip_path);
            List<Map> result = db.executeSqlQuery(String.format("select status from fuse where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            if (!(zip.exists() && status == 2)){
                log.error(String.format("[Fuse] task_id [%s] no file to download, maybe task isn't over!", task_id));
                return null;
            }
            if (!(zip.exists())){
                ZipUtils.zip(static_path, zip_path);
            }
            log.debug(String.format("[Fuse] task_id [%s] download successfully!", task_id));
            return DownloadUtils.download(zip);
        } catch (Exception e){
            log.error(String.format("[Fuse] task_id [%s] download failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return null;
        }
    }

    @GetMapping("/status")
    public AjaxResult status(@RequestParam String task_id){
        try {
            List<Map> result = db.executeSqlQuery(String.format("select status from fuse where task_id='%s'", task_id));
            int status = (int) result.get(0).get("status");
            log.debug(String.format("[Fuse] task_id [%s] has status %d", task_id, status));
            return AjaxResult.success(String.format("[Fuse] task_id [%s] has status %d", task_id, status), status);
        }catch (Exception e){
            log.error(String.format("[Fuse] task_id [%s] get status failed!", task_id));
            log.error(ExceptionUtil.getExceptionMessage(e));
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

}
