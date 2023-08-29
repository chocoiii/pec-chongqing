package com.pec.quartz.controller;

import java.util.List;

import com.pec.common.json.JSONObject;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import com.pec.common.annotation.Log;
import com.pec.common.core.controller.BaseController;
import com.pec.common.core.domain.AjaxResult;
import com.pec.common.core.page.TableDataInfo;
import com.pec.common.enums.BusinessType;
import com.pec.common.utils.StringUtils;
import com.pec.common.utils.poi.ExcelUtil;
import com.pec.quartz.domain.SysJob;
import com.pec.quartz.domain.SysJobLog;
import com.pec.quartz.service.ISysJobLogService;
import com.pec.quartz.service.ISysJobService;

/**
 * 调度日志操作处理
 * 
 * @author pec
 */
@RestController
@RequestMapping("/monitor/jobLog")
public class SysJobLogController extends BaseController
{
    private String prefix = "monitor/job";

    @Autowired
    private ISysJobService jobService;

    @Autowired
    private ISysJobLogService jobLogService;

    @RequiresPermissions("monitor:job:view")
    @GetMapping()
    public JSONObject jobLog(@RequestParam(value = "jobId", required = false) Long jobId)
    {
        JSONObject jsonObject = new JSONObject();
        if (StringUtils.isNotNull(jobId))
        {
            SysJob job = jobService.selectJobById(jobId);
            jsonObject.put("job", job);
        }
        return jsonObject;
    }

    @RequiresPermissions("monitor:job:list")
    @PostMapping("/list")
    public TableDataInfo list(SysJobLog jobLog)
    {
        startPage();
        List<SysJobLog> list = jobLogService.selectJobLogList(jobLog);
        return getDataTable(list);
    }

    @Log(title = "调度日志", businessType = BusinessType.EXPORT)
    @RequiresPermissions("monitor:job:export")
    @PostMapping("/export")
    public AjaxResult export(SysJobLog jobLog)
    {
        List<SysJobLog> list = jobLogService.selectJobLogList(jobLog);
        ExcelUtil<SysJobLog> util = new ExcelUtil<SysJobLog>(SysJobLog.class);
        return util.exportExcel(list, "调度日志");
    }

    @Log(title = "调度日志", businessType = BusinessType.DELETE)
    @RequiresPermissions("monitor:job:remove")
    @PostMapping("/remove")
    public AjaxResult remove(String ids)
    {
        return toAjax(jobLogService.deleteJobLogByIds(ids));
    }

    @RequiresPermissions("monitor:job:detail")
    @GetMapping("/detail/{jobLogId}")
    public JSONObject detail(@PathVariable("jobLogId") Long jobLogId)
    {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", "jobLog");
        jsonObject.put("jobLog", jobLogService.selectJobLogById(jobLogId));
        return jsonObject;
    }

    @Log(title = "调度日志", businessType = BusinessType.CLEAN)
    @RequiresPermissions("monitor:job:remove")
    @PostMapping("/clean")
    public AjaxResult clean()
    {
        jobLogService.cleanJobLog();
        return success();
    }
}
