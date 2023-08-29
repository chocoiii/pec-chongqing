package com.pec.web.controller.system_page;

import com.pec.common.core.domain.AjaxResult;
import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.json.JSONObject;
import com.pec.common.json.common.CommonController;
import com.pec.common.utils.ExceptionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/KnowledgeAudit")
public class KnowledgeAudit {
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from knowledge_audit");
            log.debug("[Knowledge Audit] init successfully!");
            return AjaxResult.success("[[Knowledge Audit] init successfully!", result);
        }catch (Exception e){
            log.error("[Knowledge Audit] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object knowledge_type = params.get("knowledge_type");
            Object status = params.get("status");
            Object severity_level = params.get("severity_level");
            Object entry_person = params.get("entry_person");
            JSONObject query_param = new JSONObject();
            String sql = null;
            if(knowledge_type != null){
                query_param.put("knowledge_type", knowledge_type);
            }
            if(status != null){
                query_param.put("status", status);
            }
            if(severity_level != null){
                query_param.put("severity_level", severity_level);
            }
            if(entry_person != null){
                query_param.put("entry_person", entry_person);
            }
            Set<String> keys = query_param.keySet();
            String[] arr = keys.toArray(new String[keys.size()]);
            switch (query_param.size()){
                case 1:
                    sql = String.format("select * from knowledge_audit where %s='%s'",
                            arr[0],
                            query_param.get(arr[0]));
                    break;
                case 2:
                    sql = String.format("select * from knowledge_audit where %s='%s' and %s='%s'",
                            arr[0],
                            query_param.get(arr[0]),
                            arr[1],
                            query_param.get(arr[1]));
                    break;
                case 3:
                    sql = String.format("select * from knowledge_audit where %s='%s' and %s='%s' and %s='%s'",
                            arr[0],
                            query_param.get(arr[0]),
                            arr[1],
                            query_param.get(arr[1]),
                            arr[2],
                            query_param.get(arr[2]));
                    break;
                case 4:
                    sql = String.format("select * from knowledge_audit where %s='%s' and %s='%s' and %s='%s' and %s='%s'",
                            arr[0],
                            query_param.get(arr[0]),
                            arr[1],
                            query_param.get(arr[1]),
                            arr[2],
                            query_param.get(arr[2]),
                            arr[3],
                            query_param.get(arr[3]));
                    break;
            }
            List result = db.executeSqlQuery(sql);
            query_param.clear();
            log.debug("[Knowledge Audit] search successfully!");
            return AjaxResult.success("[Knowledge Audit] search successfully!", result);
        } catch (Exception e){
            log.error("[Knowledge Audit] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/create")
    @ResponseBody
    public AjaxResult create(@RequestParam String knowledge_type,
                             @RequestParam String severity_level,
                             @RequestParam String description,
                             @RequestParam String entry_person,
                             @RequestParam String audit_person){
        try {
            LocalDateTime date = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String format_date = date.format(formatter);
            String sql = String.format("insert into knowledge_audit values(null,'%s','%s','%s','%s','%s','未通过',null,'%s')", knowledge_type, severity_level, description, format_date, entry_person, audit_person);
            db.executeSqlUpdate(sql);
            log.debug("[Knowledge Audit] create successfully!");
            return AjaxResult.success("[Knowledge Audit] create successfully!");
        }catch (Exception e){
            log.error("[Knowledge Audit] create failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @GetMapping("/AlreadyInit")
    @ResponseBody
    public AjaxResult AlreadyInit(){
        try {
            List result = db.executeSqlQuery("select * from knowledge_audit where status='通过'");
            log.debug("[Knowledge Audit] AlreadyInit successfully!");
            return AjaxResult.success("[Knowledge Audit] AlreadyInit successfully!", result);
        }catch (Exception e){
            log.error("[Knowledge Audit] AlreadyInit failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
