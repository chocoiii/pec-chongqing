package com.pec.web.controller.system_page;

import com.pec.common.core.domain.AjaxResult;
import com.pec.common.db.DBAccessJDBCImply;
import com.pec.common.json.JSONObject;
import com.pec.common.utils.ExceptionUtil;
import com.pec.common.json.common.CommonController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/FaultList")
public class FaultList {

    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    DBAccessJDBCImply db;

    @GetMapping("/init")
    @ResponseBody
    public AjaxResult init(){
        try {
            List result = db.executeSqlQuery("select * from fault_list");
            log.debug("[Fault List] init successfully!");
            return AjaxResult.success("[Fault List] init successfully!", result);
        } catch (Exception e){
            log.error("[Fault List] init failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }

    @PostMapping("/search")
    @ResponseBody
    public AjaxResult search(@RequestBody Map params){
        try {
            Object CZ = params.get("CZ");
            Object CDZ = params.get("CDZ");
            Object YJSJ = params.get("YJSJ");
            JSONObject query_param = new JSONObject();
            String sql = null;
            if(CZ != null){
                query_param.put("CZ", CZ);
            }
            if(CDZ != null){
                query_param.put("CDZ", CDZ);
            }
            if(YJSJ != null){
                query_param.put("YJSJ", YJSJ);
            }
            Set<String> keys = query_param.keySet();
            String[] arr = keys.toArray(new String[keys.size()]);
            switch (query_param.size()){
                case 1:
                    sql = String.format("select * from fault_list where %s like '%%%s%%'",
                            arr[0],
                            query_param.get(arr[0]));
                    break;
                case 2:
                    sql = String.format("select * from fault_list where %s like '%%%s%%' and %s like '%%%s%%'",
                            arr[0],
                            query_param.get(arr[0]),
                            arr[1],
                            query_param.get(arr[1]));
                    break;
                case 3:
                    sql = String.format("select * from fault_list where %s like '%%%s%%' and %s like '%%%s%%' and %s like '%%%s%%'",
                            arr[0],
                            query_param.get(arr[0]),
                            arr[1],
                            query_param.get(arr[1]),
                            arr[2],
                            query_param.get(arr[2]));
                    break;
            }
            List result = db.executeSqlQuery(sql);
            query_param.clear();
            log.debug("[Fault List] search successfully!");
            return AjaxResult.success("[Fault List] search successfully!", result);
        } catch (Exception e){
            log.error("[Fault List] search failed!");
            return AjaxResult.error(ExceptionUtil.getExceptionMessage(e));
        }
    }
}
