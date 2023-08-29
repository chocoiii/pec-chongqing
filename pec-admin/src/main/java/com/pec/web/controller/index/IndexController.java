package com.pec.web.controller.index;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/zhnyIndex")
public class IndexController {

    @GetMapping(value = "/index")
    public String getJsp(){
        return "/zhnyFirstPage/index";
    }
}
