package com.pec.web.controller.monitor;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.pec.common.core.controller.BaseController;
import com.pec.framework.web.domain.Server;
import org.springframework.web.bind.annotation.RestController;

/**
 * 服务器监控
 * 
 * @author pec
 */
@RestController
@RequestMapping("/monitor/server")
public class ServerController extends BaseController
{
    private String prefix = "monitor/server";

    @RequiresPermissions("monitor:server:view")
    @GetMapping()
    public Server server(ModelMap mmap) throws Exception
    {
        Server server = new Server();
        server.copyTo();
        return server;
    }
}
