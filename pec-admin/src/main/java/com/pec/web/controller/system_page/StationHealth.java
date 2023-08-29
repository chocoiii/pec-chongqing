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
@RequestMapping("/StationHealth")
public class StationHealth {

    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from station_health");
            log.debug("[Station Health] init successfully!");
            return AjaxResult.success("[Station Health] init successfully!", result);
        } catch (Exception e){
            log.error("[Station Health] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object QY = params.get("QY");
            Object CZ = params.get("CZ");
            String sql = null;
            if(QY == null){
                sql = String.format("select * from station_health where CZ like '%%%s%%'", CZ);
            }
            else if(CZ == null){
                sql = String.format("select * from station_health where QY like '%%%s%%'", QY);
            }
            else{
                sql = String.format("select * from station_health where QY like '%%%s%%' and CZ like '%%%s%%'", QY, CZ);
            }
            List result = db.executeSqlQuery(sql);
            log.debug("[Station Health] search successfully!");
            return AjaxResult.success("[Station Health] search successfully!", result);
        } catch (Exception e){
            log.error("[Station Health] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
