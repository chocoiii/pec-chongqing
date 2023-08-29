package com.pec.web.controller.system_page;

import com.pec.common.core.domain.AjaxResult;
import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.utils.ExceptionUtil;
import com.pec.common.json.common.CommonController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ChargeFault")
public class ChargeFault {

    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from charge_fault");
            log.debug("[Charge Fault] init successfully!");
            return AjaxResult.success("[Charge Fault] init successfully!", result);
        } catch (Exception e){
            log.error("[Charge Fault] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object CZ = params.get("CZ");
            String sql = String.format("select * from charge_fault where CZ like '%%%s%%'", CZ);
            List result = db.executeSqlQuery(sql);
            log.debug("[Charge Fault] search successfully!");
            return AjaxResult.success("[Charge Fault] search successfully!", result);
        } catch (Exception e){
            log.error("[Charge Fault] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
