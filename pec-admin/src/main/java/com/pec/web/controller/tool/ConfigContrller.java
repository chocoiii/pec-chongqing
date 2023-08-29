package com.pec.web.controller.tool;

import com.pec.common.json.JSONObject;
import com.pec.framework.web.service.ConfigService;
import com.pec.framework.web.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tool/config")
public class ConfigContrller {
    @Autowired
    private ConfigService configService;

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/getKey")
    public JSONObject getKey(@RequestParam String configKey)
    {
        JSONObject jsonObject = new JSONObject();
        String list = configService.getKey(configKey);
        jsonObject.put("key",list);
        return jsonObject;
    }

    @GetMapping("/getPrincipalProperty")
    public JSONObject getPrincipalProperty(@RequestParam String property)
    {
        JSONObject jsonObject = new JSONObject();
        Object list = permissionService.getPrincipalProperty(property);
        jsonObject.put("property",list);
        return jsonObject;
    }
}
